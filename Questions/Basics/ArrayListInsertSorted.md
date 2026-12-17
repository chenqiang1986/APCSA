# ArrayList: Insert in Order

**Question ID:** `Basics/ArrayListInsertSorted`  
**Points:** 10

## Task

Write a class named `SortedInserter` with one static method:

```java
public static void insertSorted(ArrayList<Integer> nums, int value)
```

The list `nums` is already sorted from smallest to largest. The method adds `value` to the list so that the list is still sorted.

- Change the list that was passed in. The method returns nothing.
- Find the right position with a loop. Do not use `Collections.sort` or the list's `sort` method.
- `value` may belong at the start, in the middle or at the end.
- The list may be empty, and it may already contain `value`.

### Examples

| `nums` before   | Call                                     | `nums` afterward   |
|-----------------|------------------------------------------|--------------------|
| `[2, 5, 9]`     | `SortedInserter.insertSorted(nums, 7)`   | `[2, 5, 7, 9]`     |
| `[2, 5, 9]`     | `SortedInserter.insertSorted(nums, 1)`   | `[1, 2, 5, 9]`     |
| `[2, 5, 9]`     | `SortedInserter.insertSorted(nums, 12)`  | `[2, 5, 9, 12]`    |
| `[2, 5, 9]`     | `SortedInserter.insertSorted(nums, 5)`   | `[2, 5, 5, 9]`     |
| `[]`            | `SortedInserter.insertSorted(nums, 4)`   | `[4]`              |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/ArrayListInsertSorted/SortedInserter.java
```

- The class must be `public class SortedInserter`.
- Start the file with `import java.util.ArrayList;`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
