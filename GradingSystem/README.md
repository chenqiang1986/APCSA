# Grading system

Graders are Java programs. They are compiled together with the student's code, so they can call the student's classes directly: create objects, call methods, check state, feed console input and read console output.

## How a submission is graded

`grade.sh <Student> <QuestionID>`:

1. Compiles `framework/` (the `grading.GraderBase` class).
2. Compiles the student's `.java` files. If this fails, the result is **COMPILE_ERROR**.
3. Compiles `graders/<QuestionID>/*.java` against the student's classes. If this fails, the student's class or method has the wrong name or signature: **MISSING_CLASS_OR_METHOD**.
4. Runs `QuestionGrader` in a separate JVM with an overall time limit (`GRADER_TIME_LIMIT`, default 60 s). Each test also has its own timeout (default 2 s), so an infinite loop fails only that test.
5. Prints a log, then a last line `SCORE <earned> <max> <STATUS>`.

`run_grading.sh` turns a list of changed files (stdin) or `--all` into (student, question) pairs, runs `grade.sh` on each, and writes a Markdown report. The GitHub workflow posts that report on the PR.

## Writing a grader

Create `graders/<QuestionID>/QuestionGrader.java`. Use the default package, extend `GraderBase`, and register tests in `tests()`:

```java
import grading.GraderBase;

public class QuestionGrader extends GraderBase {
    public static void main(String[] args) { new QuestionGrader().run(); }

    @Override
    protected void tests() {
        // test(name, points, body)  or  test(name, points, timeoutMs, body)
        test("add(1, 2) returns 3", 2, () -> assertEquals(3, Calculator.add(1, 2)));
    }
}
```

The maximum score is the sum of all the tests' points.

### Available helpers

| Helper | Use |
|---|---|
| `assertEquals(expected, actual[, context])` | objects, ints and longs |
| `assertEquals(expected, actual, tolerance[, context])` | doubles |
| `assertTrue(cond, msg)`, `assertFalse(cond, msg)`, `fail(msg)` | general checks |
| `assertThrows(Type.class, () -> ...)` | expected exceptions |
| `captureOutput(() -> ...)` | returns what the code printed |
| `runWithInput("3\n4\n", () -> ...)` | supplies `System.in` (for `Scanner`), returns the output |

### Example: testing a stateful class

```java
test("BankAccount deposit and withdraw", 3, () -> {
    BankAccount acct = new BankAccount(100);
    acct.deposit(50);
    assertEquals(150.0, acct.getBalance(), 1e-9, "after deposit(50)");
    assertFalse(acct.withdraw(1000), "withdraw more than balance should return false");
    assertEquals(150.0, acct.getBalance(), 1e-9, "balance unchanged after failed withdraw");
});
```

### Example: testing a program that uses Scanner

```java
test("prints the sum of two inputs", 2, () -> {
    String out = runWithInput("3\n4\n", () -> SumProgram.main(new String[0]));
    assertTrue(out.trim().endsWith("7"), "expected output to end with 7 but was: " + out);
});
```

### Checking structure with reflection

If the grader calls a method that doesn't exist, it fails to compile and the whole question scores 0. For partial credit when some methods are missing, call them through reflection inside a test:

```java
test("has static method square(int)", 1, () -> {
    java.lang.reflect.Method m = Class.forName("MathUtil").getMethod("square", int.class);
    assertTrue(java.lang.reflect.Modifier.isStatic(m.getModifiers()), "square must be static");
    assertEquals(9, m.invoke(null, 3));
});
```

## Limits

- **Graders are public.** Students can read `graders/` in this repo. To keep tests hidden, put the graders in a private repo and have the workflow check it out using a token.
- **Student code runs in the same JVM as the grader.** A student who sets out to cheat could interfere with it, for example by writing the result file. Review submissions before merging.
- The workflow always uses `GradingSystem/` from the **base branch**, so a PR can't change its own grader. The workflow file itself comes from the PR, though, so protect `main` and review any PR that touches `.github/` or `GradingSystem/`. The report warns about these.
