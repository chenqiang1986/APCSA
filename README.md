# APCSA

Java practice questions with automatic grading on every pull request.

```
Questions/                  Question descriptions (Markdown), organized in folders
  Basics/AddTwoNumbers.md
StudentUpload/              Student code, one folder per student
  <StudentName>/
    Basics/AddTwoNumbers/Calculator.java
GradingSystem/              Java graders + scripts that run them
  framework/grading/GraderBase.java
  graders/Basics/AddTwoNumbers/QuestionGrader.java
  grade.sh                  grade one student on one question
  run_grading.sh            grade many, write a Markdown report
.github/workflows/
  autograde.yml             runs the grader when a PR touches StudentUpload/
```

The **question ID** is the question's path without `.md`, e.g. `Basics/AddTwoNumbers`.
The same path is used in all three places:

| What | Where |
|---|---|
| Question | `Questions/Basics/AddTwoNumbers.md` |
| Student code | `StudentUpload/<Name>/Basics/AddTwoNumbers/*.java` |
| Grader | `GradingSystem/graders/Basics/AddTwoNumbers/QuestionGrader.java` |

## For students

1. Create a branch (or fork the repo).
2. Put your code in `StudentUpload/<YourName>/<QuestionID>/`. See [StudentUpload/README.md](StudentUpload/README.md).
3. Open a pull request. The **Autograde** check compiles and tests your code and posts the score as a PR comment.
4. Push more commits to the same PR to re-grade.

## For the teacher

- Add a question: see [Questions/README.md](Questions/README.md).
- Write its grader: see [GradingSystem/README.md](GradingSystem/README.md).
- Grade locally (needs JDK 11+):

  ```bash
  GradingSystem/grade.sh ExampleStudent Basics/AddTwoNumbers
  GradingSystem/run_grading.sh --all
  ```

- Grade everyone on GitHub: **Actions → Autograde → Run workflow**.
