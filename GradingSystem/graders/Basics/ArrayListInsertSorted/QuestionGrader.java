import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/ArrayListInsertSorted.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    private static void check(List<Integer> before, int value) {
        List<Integer> after = new ArrayList<>(before);
        after.add(value);
        after.sort(null);

        ArrayList<Integer> nums = new ArrayList<>(before);
        SortedInserter.insertSorted(nums, value);
        assertEquals(after, nums, "nums " + before + ", after insertSorted(nums, " + value + ")");
    }

    @Override
    protected void tests() {
        test("insert in the middle", 2, () -> check(Arrays.asList(2, 5, 9), 7));

        test("insert at the start", 2, () -> check(Arrays.asList(2, 5, 9), 1));

        test("insert at the end", 2, () -> check(Arrays.asList(2, 5, 9), 12));

        test("value already in the list", 1, () -> {
            check(Arrays.asList(2, 5, 9), 5);
            check(Arrays.asList(4, 4, 4), 4);
        });

        test("empty list", 1, () -> check(Arrays.asList(), 4));

        test("build 100 random lists one value at a time", 2, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                List<Integer> before = new ArrayList<>();
                int size = random.nextInt(10);
                for (int i = 0; i < size; i++) {
                    int value = random.nextInt(41) - 20;
                    check(before, value);
                    before.add(value);
                    before.sort(null);
                }
            }
        });
    }
}
