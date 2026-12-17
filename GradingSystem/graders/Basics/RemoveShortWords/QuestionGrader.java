import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/RemoveShortWords.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    /** Calls the student's method on a copy of before, then checks the list and the returned count. */
    private static void check(List<String> before, int minLength, List<String> after) {
        ArrayList<String> words = new ArrayList<>(before);
        int removed = WordList.removeShortWords(words, minLength);
        String call = "words " + before + ", removeShortWords(words, " + minLength + ")";
        assertEquals(after, words, call + ": words afterward");
        assertEquals(before.size() - after.size(), removed, call + ": returned count");
    }

    @Override
    protected void tests() {
        test("removes short words and returns the count", 2, () ->
                check(Arrays.asList("cat", "horse", "ox", "tiger"), 4, Arrays.asList("horse", "tiger")));

        test("keeps words with exactly minLength letters", 2, () ->
                check(Arrays.asList("the", "to", "apple", "dog"), 3, Arrays.asList("the", "apple", "dog")));

        test("short words next to each other", 2, () -> {
            check(Arrays.asList("a", "an", "the", "apple"), 3, Arrays.asList("the", "apple"));
            check(Arrays.asList("apple", "a", "an", "to"), 3, Arrays.asList("apple"));
        });

        test("empty list, nothing removed, everything removed", 2, () -> {
            check(Arrays.asList(), 5, Arrays.asList());
            check(Arrays.asList("red", "blue"), 2, Arrays.asList("red", "blue"));
            check(Arrays.asList("a", "b", "c", "d"), 2, Arrays.asList());
        });

        test("100 random lists", 2, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                int minLength = 1 + random.nextInt(6);
                List<String> before = new ArrayList<>();
                List<String> after = new ArrayList<>();
                int size = random.nextInt(10);
                for (int i = 0; i < size; i++) {
                    String word = randomWord(random);
                    before.add(word);
                    if (word.length() >= minLength) {
                        after.add(word);
                    }
                }
                check(before, minLength, after);
            }
        });
    }

    /** A word of 1 to 6 random lowercase letters. */
    private static String randomWord(Random random) {
        int length = 1 + random.nextInt(6);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((char) ('a' + random.nextInt(26)));
        }
        return sb.toString();
    }
}
