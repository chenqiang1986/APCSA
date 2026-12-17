import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/ArrayListCountRepeats.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    private static void check(int expected, Integer... values) {
        List<Integer> before = Arrays.asList(values);
        ArrayList<Integer> nums = new ArrayList<>(before);
        assertEquals(expected, RepeatCounter.countRepeats(nums), "countRepeats(" + before + ")");
        assertEquals(before, nums, "the list should not change");
    }

    @Override
    protected void tests() {
        test("separate repeats", 2, () -> check(2, 1, 1, 2, 3, 3));

        test("same value three or more times in a row", 2, () -> {
            check(2, 5, 5, 5);
            check(4, 7, 7, 7, 7, 1, 1);
        });

        test("equal values that are not next to each other", 1, () -> check(0, 1, 2, 1, 2));

        test("empty list and one value", 2, () -> {
            check(0);
            check(0, 8);
        });

        test("large values (compare with .equals, not ==)", 2, () -> {
            check(1, 500, 500);
            check(2, -1000, -1000, 3, 2026, 2026);
        });

        test("100 random lists", 1, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                Integer[] values = new Integer[random.nextInt(12)];
                int expected = 0;
                for (int i = 0; i < values.length; i++) {
                    values[i] = 1000 * random.nextInt(3);
                    if (i > 0 && values[i].equals(values[i - 1])) {
                        expected++;
                    }
                }
                check(expected, values);
            }
        });
    }
}
