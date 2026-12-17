# Quiz Scores

**Question ID:** `Classes/QuizScores`  
**Points:** 10

## Task

Write a class named `QuizScores` that stores one student's quiz scores in an array and can report on them and change them.

Your class must have:

```java
public QuizScores(int[] scores)          // constructor
public int getScore(int index)           // the score at the given index
public int getHighest()                  // the largest score
public double getAverage()               // the average of all the scores
public int countAtLeast(int cutoff)      // how many scores are >= cutoff
public void addBonus(int points)         // adds points to every score, up to a maximum of 100
```

- Store the scores in a **private** instance variable.
- `getAverage` must keep the decimal part: the average of `80` and `85` is `82.5`, not `82.0`.
- `addBonus` changes the stored scores. A score that would go above `100` becomes exactly `100`.
- Each `QuizScores` object keeps its own scores.
- You may assume the array has at least one score, every score is from `0` to `100`, `index` is valid, and `points` is not negative.

### Examples

These calls run in order on the same object:

```java
int[] data = {70, 95, 82, 90};
QuizScores quiz = new QuizScores(data);
```

| Call                      | Returns   | Scores afterward    |
|---------------------------|-----------|---------------------|
| `quiz.getScore(2)`        | `82`      | `70, 95, 82, 90`    |
| `quiz.getHighest()`       | `95`      | `70, 95, 82, 90`    |
| `quiz.getAverage()`       | `84.25`   | `70, 95, 82, 90`    |
| `quiz.countAtLeast(90)`   | `2`       | `70, 95, 82, 90`    |
| `quiz.addBonus(8)`        | (nothing) | `78, 100, 90, 98`   |
| `quiz.countAtLeast(90)`   | `3`       | `78, 100, 90, 98`   |
| `quiz.getAverage()`       | `91.5`    | `78, 100, 90, 98`   |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Classes/QuizScores/QuizScores.java
```

- The class must be `public class QuizScores`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
