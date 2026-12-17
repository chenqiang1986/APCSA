# Remove Short Words

**Question ID:** `Basics/RemoveShortWords`  
**Points:** 10

## Task

Write a class named `WordList` with one static method:

```java
public static int removeShortWords(ArrayList<String> words, int minLength)
```

It removes every word with **fewer than** `minLength` letters from `words`, and returns how many words it removed.

- Change the list that was passed in. Do not return a new list.
- The words that are left must stay in their original order.
- A word with exactly `minLength` letters stays in the list.
- The list may be empty. You may assume that `words` and the strings in it are not `null`.

Put this line at the top of your file:

```java
import java.util.ArrayList;
```

### Examples

Each row starts with a new list:

| `words` before                 | Call                                   | Returns | `words` afterward  |
|--------------------------------|----------------------------------------|---------|--------------------|
| `[cat, horse, ox, tiger]`      | `WordList.removeShortWords(words, 4)`  | `2`     | `[horse, tiger]`   |
| `[a, an, the, apple]`          | `WordList.removeShortWords(words, 3)`  | `2`     | `[the, apple]`     |
| `[red, blue]`                  | `WordList.removeShortWords(words, 2)`  | `0`     | `[red, blue]`      |
| `[]`                           | `WordList.removeShortWords(words, 5)`  | `0`     | `[]`               |

**Hint:** when you remove an item from an `ArrayList`, every item after it moves down one index. Make sure your loop does not skip a word.

## Submission

Put your file at:

```
StudentUpload/<YourName>/Basics/RemoveShortWords/WordList.java
```

- The class must be `public class WordList`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
