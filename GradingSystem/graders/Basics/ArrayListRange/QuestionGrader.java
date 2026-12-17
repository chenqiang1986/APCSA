import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/ArrayListRange.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    private static void check(int expected, Integer... values) {
        List<Integer> before = Arrays.asList(values);
        ArrayList<Integer> nums = new ArrayList<>(before);
        assertEquals(expected, ListRange.getRange(nums), "getRange(" + before + ")");
        assertEquals(before, nums, "the list should not change");
    }

    @Override
    protected void tests() {
        test("positive values", 2, () -> check(7, 4, 9, 2, 7));

        test("largest and smallest at either end", 2, () -> {
            check(8, 1, 5, 9);
            check(8, 9, 5, 1);
        });

        test("negative values", 2, () -> {
            check(7, -3, -10, -5);
            check(8, -2, 6);
        });

        test("one value, and all values equal", 2, () -> {
            check(0, 5);
            check(0, 3, 3, 3);
        });

        test("100 random lists", 2, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                Integer[] values = new Integer[1 + random.nextInt(10)];
                for (int i = 0; i < values.length; i++) {
                    values[i] = random.nextInt(2001) - 1000;
                }
                Integer[] sorted = values.clone();
                Arrays.sort(sorted);
                check(sorted[sorted.length - 1] - sorted[0], values);
            }
        });
    }
}
