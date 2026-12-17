import grading.GraderBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/** Grader for Questions/Basics/ArrayListReverse.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    private static void check(List<String> before, List<String> after) {
        ArrayList<String> items = new ArrayList<>(before);
        ListReverser.reverse(items);
        assertEquals(after, items, "items " + before + ", after reverse(items)");
    }

    @Override
    protected void tests() {
        test("even number of items", 3, () -> {
            check(Arrays.asList("a", "b", "c", "d"), Arrays.asList("d", "c", "b", "a"));
            check(Arrays.asList("left", "right"), Arrays.asList("right", "left"));
        });

        test("odd number of items", 3, () ->
                check(Arrays.asList("red", "up", "sky"), Arrays.asList("sky", "up", "red")));

        test("empty list and one item", 2, () -> {
            check(Arrays.asList(), Arrays.asList());
            check(Arrays.asList("hi"), Arrays.asList("hi"));
        });

        test("100 random lists", 2, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                List<String> before = new ArrayList<>();
                List<String> after = new ArrayList<>();
                int size = random.nextInt(10);
                for (int i = 0; i < size; i++) {
                    String item = "item" + random.nextInt(20);
                    before.add(item);
                    after.add(0, item);
                }
                check(before, after);
            }
        });
    }
}
