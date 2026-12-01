#!/usr/bin/env python3
"""Build the GitHub Pages site into _site/.

Copies site/ (the page) and Questions/ (the Markdown), and writes
questions.json listing every question so the page knows what to show.

Usage: python3 site/build.py [owner/repo] [branch]
Run locally, then serve with:  python3 -m http.server -d _site
"""
import json
import os
import re
import shutil
import subprocess
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ROOT, "_site")


def guess_repo():
    try:
        url = subprocess.check_output(
            ["git", "-C", ROOT, "remote", "get-url", "origin"], text=True
        ).strip()
    except Exception:
        return ""
    m = re.search(r"github\.com[:/](.+?/.+?)(?:\.git)?$", url)
    return m.group(1) if m else ""


def main():
    repo = sys.argv[1] if len(sys.argv) > 1 else guess_repo()
    branch = sys.argv[2] if len(sys.argv) > 2 else "main"

    shutil.rmtree(OUT, ignore_errors=True)
    shutil.copytree(os.path.join(ROOT, "site"), OUT,
                    ignore=shutil.ignore_patterns("build.py"))
    shutil.copytree(os.path.join(ROOT, "Questions"), os.path.join(OUT, "Questions"))

    questions = []
    qdir = os.path.join(ROOT, "Questions")
    for dirpath, _, files in os.walk(qdir):
        for f in files:
            if not f.endswith(".md") or f.lower() == "readme.md":
                continue
            path = os.path.join(dirpath, f)
            qid = os.path.relpath(path, qdir)[:-3].replace(os.sep, "/")
            title = qid.rsplit("/", 1)[-1]
            with open(path, encoding="utf-8") as fh:
                for line in fh:
                    if line.startswith("# "):
                        title = line[2:].strip()
                        break
            questions.append({"id": qid, "title": title})
    questions.sort(key=lambda q: q["id"].lower())

    with open(os.path.join(OUT, "questions.json"), "w", encoding="utf-8") as fh:
        json.dump({"repo": repo, "branch": branch, "questions": questions}, fh, indent=2)
    print(f"Built {len(questions)} question(s) into {OUT} (repo={repo}, branch={branch})")


if __name__ == "__main__":
    main()
