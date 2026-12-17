import grading.GraderBase;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Random;

/** Grader for Questions/Classes/QuizScores.md */
public class QuestionGrader extends GraderBase {

    private static final double EPS = 1e-9;

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    /** Builds a QuizScores from a fresh array, so tests never share one. */
    private static QuizScores quiz(int... scores) {
        return new QuizScores(scores);
    }

    private static void assertScores(int[] expected, QuizScores actual, String context) {
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], actual.getScore(i), context + ": getScore(" + i + ")");
        }
    }

    @Override
    protected void tests() {
        test("constructor and getScore()", 1, () ->
            assertScores(new int[] {70, 95, 82, 90}, quiz(70, 95, 82, 90), "scores {70, 95, 82, 90}"));

        test("getHighest() with the highest first, middle and last", 2, () -> {
            assertEquals(95, quiz(95, 70, 82).getHighest(), "scores {95, 70, 82}: getHighest()");
            assertEquals(95, quiz(70, 95, 82).getHighest(), "scores {70, 95, 82}: getHighest()");
            assertEquals(95, quiz(70, 82, 95).getHighest(), "scores {70, 82, 95}: getHighest()");
        });

        test("getAverage() keeps the decimal part", 2, () -> {
            assertEquals(84.25, quiz(70, 95, 82, 90).getAverage(), EPS, "scores {70, 95, 82, 90}: getAverage()");
            assertEquals(82.5, quiz(80, 85).getAverage(), EPS, "scores {80, 85}: getAverage()");
        });

        test("countAtLeast() includes scores equal to the cutoff", 1, () -> {
            assertEquals(2, quiz(70, 95, 82, 90).countAtLeast(90), "scores {70, 95, 82, 90}: countAtLeast(90)");
            assertEquals(4, quiz(70, 95, 82, 90).countAtLeast(0), "scores {70, 95, 82, 90}: countAtLeast(0)");
            assertEquals(0, quiz(70, 95, 82, 90).countAtLeast(96), "scores {70, 95, 82, 90}: countAtLeast(96)");
        });

        test("addBonus() changes every score", 1, () -> {
            QuizScores q = quiz(50, 60, 70);
            q.addBonus(5);
            assertScores(new int[] {55, 65, 75}, q, "scores {50, 60, 70}, after addBonus(5)");
        });

        test("addBonus() never goes above 100", 1, () -> {
            QuizScores q = quiz(70, 95, 92, 100);
            q.addBonus(8);
            assertScores(new int[] {78, 100, 100, 100}, q, "scores {70, 95, 92, 100}, after addBonus(8)");
        });

        test("private, non-static fields; objects are independent", 1, () -> {
            int instanceFields = 0;
            for (Field f : QuizScores.class.getDeclaredFields()) {
                int mod = f.getModifiers();
                if (Modifier.isStatic(mod)) {
                    if (!Modifier.isFinal(mod)) {
                        fail("field '" + f.getName() + "' should not be static");
                    }
                    continue;
                }
                instanceFields++;
                assertTrue(Modifier.isPrivate(mod), "field '" + f.getName() + "' should be private");
            }
            assertTrue(instanceFields > 0, "QuizScores should store the scores in an instance variable");

            QuizScores a = quiz(10, 20);
            QuizScores b = quiz(30, 40, 50);
            b.addBonus(5);
            assertScores(new int[] {10, 20}, a, "first object, after addBonus(5) on a second one");
            assertScores(new int[] {35, 45, 55}, b, "second object, after addBonus(5)");
        });

        test("one score, and 100 random arrays", 1, () -> {
            Random random = new Random(2026);
            for (int t = 0; t < 100; t++) {
                int[] expected = new int[t == 0 ? 1 : 1 + random.nextInt(8)];
                for (int i = 0; i < expected.length; i++) {
                    expected[i] = random.nextInt(101);
                }
                QuizScores q = new QuizScores(expected.clone());
                check(expected, q, random.nextInt(101), "scores " + Arrays.toString(expected));

                int bonus = random.nextInt(30);
                String name = "scores " + Arrays.toString(expected) + ", after addBonus(" + bonus + ")";
                q.addBonus(bonus);
                for (int i = 0; i < expected.length; i++) {
                    expected[i] = Math.min(100, expected[i] + bonus);
                }
                assertScores(expected, q, name);
                // Highest, average and count must reflect the changed scores.
                check(expected, q, random.nextInt(101), name);
            }
        });
    }

    private static void check(int[] expected, QuizScores q, int cutoff, String name) {
        assertEquals(Arrays.stream(expected).max().getAsInt(), q.getHighest(), name + ": getHighest()");
        assertEquals(Arrays.stream(expected).average().getAsDouble(), q.getAverage(), EPS, name + ": getAverage()");
        assertEquals(Arrays.stream(expected).filter(s -> s >= cutoff).count(), q.countAtLeast(cutoff),
                name + ": countAtLeast(" + cutoff + ")");
    }
}
