# ArrayList: Reverse

**Question ID:** `Basics/ArrayListReverse`  
**Points:** 10

## Task

Write a class named `ListReverser` with one static method:

```java
public static void reverse(ArrayList<String> items)
```

It reverses the order of the items in the list.

- Change the list that was passed in. The method returns nothing.
- Write the loop yourself. Do not use `Collections.reverse` or the list's `reversed` method.
- The list may be empty.

### Examples

| `items` before     | `items` after `ListReverser.reverse(items)` |
|--------------------|---------------------------------------------|
| `[a, b, c, d]`     | `[d, c, b, a]`                              |
| `[red, up, sky]`   | `[sky, up, red]`                            |
| `[hi]`             | `[hi]`                                      |
| `[]`               | `[]`                                        |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/ArrayListReverse/ListReverser.java
```

- The class must be `public class ListReverser`.
- Start the file with `import java.util.ArrayList;`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
