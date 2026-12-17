# ArrayList: Unique Words

**Question ID:** `Basics/ArrayListUniqueWords`  
**Points:** 10

## Task

Write a class named `UniqueWords` with one static method:

```java
public static ArrayList<String> getUnique(ArrayList<String> words)
```

It returns a **new** list that has each different word from `words` exactly once.

- Keep the words in the order in which they first appear.
- Do not change the original list.
- Uppercase and lowercase matter: `"Cat"` and `"cat"` are different words.
- The list may be empty. In that case, return an empty list.

### Examples

| `words`                       | `UniqueWords.getUnique(words)`  |
|-------------------------------|---------------------------------|
| `[cat, dog, cat, bird, dog]`  | `[cat, dog, bird]`              |
| `[Cat, cat]`                  | `[Cat, cat]`                    |
| `[hi, hi, hi]`                | `[hi]`                          |
| `[]`                          | `[]`                            |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/ArrayListUniqueWords/UniqueWords.java
```

- The class must be `public class UniqueWords`.
- Start the file with `import java.util.ArrayList;`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
