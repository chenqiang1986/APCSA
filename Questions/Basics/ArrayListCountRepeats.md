# ArrayList: Count Repeats

**Question ID:** `Basics/ArrayListCountRepeats`  
**Points:** 10

## Task

Write a class named `RepeatCounter` with one static method:

```java
public static int countRepeats(ArrayList<Integer> nums)
```

It returns how many values in the list are equal to the value **just before** them.

- The first value has nothing before it, so it never counts.
- Do not change the list.
- The list may be empty or have only one value. In both cases, return `0`.

### Examples

| `nums`                     | `RepeatCounter.countRepeats(nums)` |
|----------------------------|------------------------------------|
| `[1, 1, 2, 3, 3]`          | `2`                                |
| `[5, 5, 5]`                | `2`                                |
| `[1, 2, 1, 2]`             | `0`                                |
| `[500, 500]`               | `1`                                |
| `[]`                       | `0`                                |

**Hint:** an `ArrayList<Integer>` holds `Integer` objects. Compare two of them with `.equals`, or store them in `int` variables first. Using `==` directly on two `Integer` objects can give the wrong answer.

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/ArrayListCountRepeats/RepeatCounter.java
```

- The class must be `public class RepeatCounter`.
- Start the file with `import java.util.ArrayList;`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
