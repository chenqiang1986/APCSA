#!/usr/bin/env bash
# Grade many submissions and write a Markdown report.
#
#   GradingSystem/run_grading.sh --all                 # every submission in StudentUpload/
#   git diff --name-only A B | GradingSystem/run_grading.sh   # only those touched by the paths on stdin
#
# A path StudentUpload/<Student>/<Question/Path>/<File>.java means
# "grade <Student> on question <Question/Path>".
#
# Report goes to $REPORT_FILE (default: grading-report.md) and is echoed to stdout.
# Exit code: 0 if every graded submission got full marks, 1 otherwise.
set -u

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
REPORT_FILE="${REPORT_FILE:-grading-report.md}"
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT

cd "$ROOT"
if [ "${1:-}" = "--all" ]; then
    find StudentUpload -name '*.java' -type f > "$tmp/paths"
else
    cat > "$tmp/paths"
fi

# Turn file paths into unique "Student<TAB>Question" pairs.
while IFS= read -r p; do
    case "$p" in
        StudentUpload/*/*/*.java) ;;
        *) continue ;;
    esac
    rest="${p#StudentUpload/}"
    student="${rest%%/*}"
    question="$(dirname "${rest#*/}")"
    [ -d "StudentUpload/$student/$question" ] || continue   # deleted in this change
    printf '%s\t%s\n' "$student" "$question"
done < "$tmp/paths" | sort -u > "$tmp/pairs"

all_full=1
{
    echo "## Autograder results"
    echo
    if [ ! -s "$tmp/pairs" ]; then
        echo "No Java submissions found under \`StudentUpload/<Name>/<Question>/\`."
    else
        echo "| Student | Question | Score | Result |"
        echo "|---|---|---|---|"
    fi
} > "$tmp/head"
: > "$tmp/details"

while IFS="$(printf '\t')" read -r student question; do
    "$ROOT/GradingSystem/grade.sh" "$student" "$question" > "$tmp/out" 2>&1
    last="$(tail -n 1 "$tmp/out")"
    read -r _ earned max status <<< "$last"
    case "$status" in
        OK)
            if [ "$earned" = "$max" ]; then icon="✅ All tests passed"
            else icon="❌ Some tests failed"; all_full=0; fi
            score="$earned / $max" ;;
        COMPILE_ERROR)           icon="❌ Compile error"; score="0"; all_full=0 ;;
        MISSING_CLASS_OR_METHOD) icon="❌ Missing class or method"; score="0"; all_full=0 ;;
        NO_GRADER)               icon="⚠️ No grader for this question"; score="–"; all_full=0 ;;
        NO_SUBMISSION)           icon="⚠️ No .java files"; score="–"; all_full=0 ;;
        *)                       icon="❌ Crashed / timed out"; score="0"; all_full=0 ;;
    esac
    echo "| $student | \`$question\` | $score | $icon |" >> "$tmp/head"
    {
        echo
        echo "<details><summary><b>$student</b> — $question — $score</summary>"
        echo
        echo '```text'
        sed '$d' "$tmp/out"
        echo '```'
        echo "</details>"
    } >> "$tmp/details"
done < "$tmp/pairs"

if [ -n "${EXTRA_NOTE:-}" ]; then
    printf '\n%s\n' "$EXTRA_NOTE" >> "$tmp/details"
fi

cat "$tmp/head" "$tmp/details" > "$REPORT_FILE"
cat "$REPORT_FILE"

[ "$all_full" -eq 1 ]
