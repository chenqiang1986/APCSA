#!/usr/bin/env bash
# Grade one student's submission for one question.
#
#   GradingSystem/grade.sh <StudentName> <QuestionPath>
#   GradingSystem/grade.sh ExampleStudent Basics/AddTwoNumbers
#
# Prints a human-readable log, and as its LAST line:
#   SCORE <earned> <max> <STATUS>
# STATUS is one of: OK, NO_SUBMISSION, NO_GRADER, COMPILE_ERROR,
#                   MISSING_CLASS_OR_METHOD, CRASH
set -u

if [ $# -ne 2 ]; then
    echo "Usage: $0 <StudentName> <QuestionPath>" >&2
    exit 2
fi

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
student="$1"
question="${2%/}"
sub_dir="$ROOT/StudentUpload/$student/$question"
grader_dir="$ROOT/GradingSystem/graders/$question"
framework_dir="$ROOT/GradingSystem/framework"
time_limit="${GRADER_TIME_LIMIT:-60}"

finish() { # finish <earned> <max> <status>
    echo "SCORE $1 $2 $3"
    exit 0
}

[ -d "$grader_dir" ] || { echo "No grader exists for question '$question'."; finish 0 0 NO_GRADER; }
[ -d "$sub_dir" ]    || { echo "No submission folder: StudentUpload/$student/$question"; finish 0 0 NO_SUBMISSION; }

build="$(mktemp -d)"
trap 'rm -rf "$build"' EXIT
mkdir -p "$build/framework" "$build/student" "$build/grader" "$build/work"

# javac @argfile: one quoted path per line (handles spaces in names).
list_java() { # list_java <dir> <maxdepth> <outfile>
    find "$1" -maxdepth "$2" -name '*.java' -type f | sed 's/\\/\\\\/g; s/.*/"&"/' > "$3"
    [ -s "$3" ]
}

JAVAC=(javac -encoding UTF-8 -nowarn -Xlint:none)

list_java "$framework_dir" 10 "$build/framework.txt"
if ! "${JAVAC[@]}" -d "$build/framework" @"$build/framework.txt" > "$build/log" 2>&1; then
    echo "Internal error: grading framework failed to compile:"; cat "$build/log"
    finish 0 0 CRASH
fi

if ! list_java "$sub_dir" 1 "$build/student.txt"; then
    echo "No .java files found in StudentUpload/$student/$question"
    finish 0 0 NO_SUBMISSION
fi
echo "Submitted files:"
find "$sub_dir" -maxdepth 1 -name '*.java' -type f -exec basename {} \; | sed 's/^/  /'
echo

if ! "${JAVAC[@]}" -d "$build/student" @"$build/student.txt" > "$build/log" 2>&1; then
    echo "Your code does not compile:"
    sed "s#$sub_dir/##g" "$build/log"
    finish 0 0 COMPILE_ERROR
fi

list_java "$grader_dir" 10 "$build/grader.txt"
if ! "${JAVAC[@]}" -cp "$build/framework:$build/student" -d "$build/grader" @"$build/grader.txt" > "$build/log" 2>&1; then
    echo "Your code compiles, but the grader cannot find the class/method it needs."
    echo "Check class names, method names, parameter types, return types and 'static'."
    echo
    grep -E 'error:|symbol:|location:|required:|found:' "$build/log" | sed "s#$grader_dir/##g"
    finish 0 0 MISSING_CLASS_OR_METHOD
fi

timeout_cmd=()
if command -v timeout >/dev/null 2>&1; then timeout_cmd=(timeout "$time_limit")
elif command -v gtimeout >/dev/null 2>&1; then timeout_cmd=(gtimeout "$time_limit")
fi

result_file="$build/result.txt"
( cd "$build/work" && ${timeout_cmd[@]+"${timeout_cmd[@]}"} java -Xss8m -Xmx512m \
    -Dgrading.resultFile="$result_file" \
    -cp "$build/framework:$build/student:$build/grader" QuestionGrader < /dev/null )
code=$?

if [ -s "$result_file" ]; then
    read -r earned max < "$result_file"
    finish "$earned" "$max" OK
fi

echo
if [ "$code" -eq 124 ]; then
    echo "Grading timed out after ${time_limit}s."
else
    echo "Grading crashed (exit code $code). Did your code call System.exit()?"
fi
finish 0 0 CRASH
