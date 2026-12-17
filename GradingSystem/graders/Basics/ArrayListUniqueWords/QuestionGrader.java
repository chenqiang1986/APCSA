import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/ArrayListUniqueWords.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    private static void check(List<String> before, List<String> expected) {
        ArrayList<String> words = new ArrayList<>();
        for (String word : before) {
            words.add(new String(word)); // separate objects, so comparing with == fails
        }
        ArrayList<String> result = UniqueWords.getUnique(words);
        assertEquals(expected, result, "getUnique(" + before + ")");
        assertEquals(before, words, "the original list should not change");
        assertTrue(result != words, "getUnique(" + before + ") should return a new list, not the original");
    }

    @Override
    protected void tests() {
        test("removes repeats and keeps first-appearance order", 3, () ->
                check(Arrays.asList("cat", "dog", "cat", "bird", "dog"), Arrays.asList("cat", "dog", "bird")));

        test("all words the same", 2, () ->
                check(Arrays.asList("hi", "hi", "hi"), Arrays.asList("hi")));

        test("no repeats; uppercase and lowercase differ", 2, () -> {
            check(Arrays.asList("red", "blue"), Arrays.asList("red", "blue"));
            check(Arrays.asList("Cat", "cat"), Arrays.asList("Cat", "cat"));
        });

        test("empty list", 1, () -> check(Arrays.asList(), Arrays.asList()));

        test("100 random lists", 2, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                List<String> before = new ArrayList<>();
                List<String> expected = new ArrayList<>();
                int size = random.nextInt(12);
                for (int i = 0; i < size; i++) {
                    String word = "w" + random.nextInt(6);
                    before.add(word);
                    if (!expected.contains(word)) {
                        expected.add(word);
                    }
                }
                check(before, expected);
            }
        });
    }
}
