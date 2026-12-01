import grading.GraderBase;

import java.util.Random;

/** Grader for Questions/Basics/AddTwoNumbers.md */
public class QuestionGrader extends GraderBase {

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    @Override
    protected void tests() {
        test("add(1, 2) returns 3", 2, () ->
                assertEquals(3, Calculator.add(1, 2)));

        test("add(0, 0) returns 0", 2, () ->
                assertEquals(0, Calculator.add(0, 0)));

        test("works with negative numbers", 2, () -> {
            assertEquals(-5, Calculator.add(-2, -3), "add(-2, -3)");
            assertEquals(1, Calculator.add(-2, 3), "add(-2, 3)");
            assertEquals(-1, Calculator.add(2, -3), "add(2, -3)");
        });

        test("100 random pairs", 4, () -> {
            Random random = new Random(2026);
            for (int i = 0; i < 100; i++) {
                int a = random.nextInt(2001) - 1000;
                int b = random.nextInt(2001) - 1000;
                assertEquals(a + b, Calculator.add(a, b), "add(" + a + ", " + b + ")");
            }
        });
    }
}
