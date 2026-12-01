# APCSA

Java practice questions with automatic grading on every pull request.

```
Questions/                  Question descriptions (Markdown), organized in folders
  Basics/AddTwoNumbers.md
StudentUpload/              Student code, one folder per student
  <StudentName>/
    Basics/AddTwoNumbers/Calculator.java
site/                       Question website (GitHub Pages) that renders Questions/
GradingSystem/              Java graders + scripts that run them
  framework/grading/GraderBase.java
  graders/Basics/AddTwoNumbers/QuestionGrader.java
  grade.sh                  grade one student on one question
  run_grading.sh            grade many, write a Markdown report
.github/workflows/
  autograde.yml             runs the grader when a PR touches StudentUpload/
  pages.yml                 publishes the question site
```

The **question ID** is the question's path without `.md`, e.g. `Basics/AddTwoNumbers`.
The same path is used in all three places:

| What | Where |
|---|---|
| Question | `Questions/Basics/AddTwoNumbers.md` |
| Student code | `StudentUpload/<Name>/Basics/AddTwoNumbers/*.java` |
| Grader | `GradingSystem/graders/Basics/AddTwoNumbers/QuestionGrader.java` |

## For students

**Question site: https://chenqiang1986.github.io/APCSA/**

1. Open the site, type your GitHub username at the top, and click **Save** (you only do this once).
2. Pick a question and click its **Submit … on GitHub** button. GitHub opens a new file at the right path.
3. Paste your code and click **Commit changes…**. If GitHub offers to fork the repo, accept, then click **Create pull request**.

Or do it by hand: put your code in `StudentUpload/<YourName>/<QuestionID>/` (see [StudentUpload/README.md](StudentUpload/README.md)) and open a pull request.

The **Autograde** check compiles and tests your code and posts the score as a PR comment. Push more commits to the same PR to re-grade.

## For the teacher

- Add a question: see [Questions/README.md](Questions/README.md).
- Write its grader: see [GradingSystem/README.md](GradingSystem/README.md).
- Grade locally (needs JDK 11+):

  ```bash
  GradingSystem/grade.sh ExampleStudent Basics/AddTwoNumbers
  GradingSystem/run_grading.sh --all
  ```

- Question site: the **Publish question site** workflow rebuilds it on every push to `main` that touches `Questions/` or `site/`. One-time setup: **Settings → Pages → Source: GitHub Actions**. Preview locally with `python3 site/build.py && python3 -m http.server -d _site`.
- Grade everyone on GitHub: **Actions → Autograde → Run workflow**.
