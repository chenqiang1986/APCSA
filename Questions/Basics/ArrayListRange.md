# ArrayList: Range

**Question ID:** `Basics/ArrayListRange`  
**Points:** 10

## Task

Write a class named `ListRange` with one static method:

```java
public static int getRange(ArrayList<Integer> nums)
```

It returns the range of the list: the largest value minus the smallest value.

- The values may be negative.
- Do not change the list.
- You may assume the list has at least one value.

### Examples

| `nums`            | `ListRange.getRange(nums)` |
|-------------------|----------------------------|
| `[4, 9, 2, 7]`    | `7`                        |
| `[-3, -10, -5]`   | `7`                        |
| `[-2, 6]`         | `8`                        |
| `[5]`             | `0`                        |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/ArrayListRange/ListRange.java
```

- The class must be `public class ListRange`.
- Start the file with `import java.util.ArrayList;`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
