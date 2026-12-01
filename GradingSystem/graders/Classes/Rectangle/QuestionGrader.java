import grading.GraderBase;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Random;

/** Grader for Questions/Classes/Rectangle.md */
public class QuestionGrader extends GraderBase {

    private static final double EPS = 1e-9;

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    @Override
    protected void tests() {
        test("constructor stores width and height", 2, () -> {
            Rectangle r = new Rectangle(3, 4);
            assertEquals(3.0, r.getWidth(), EPS, "new Rectangle(3, 4).getWidth()");
            assertEquals(4.0, r.getHeight(), EPS, "new Rectangle(3, 4).getHeight()");
        });

        test("getPerimeter() for 3 x 4 and 5 x 5", 2, () -> {
            assertEquals(14.0, new Rectangle(3, 4).getPerimeter(), EPS, "new Rectangle(3, 4).getPerimeter()");
            assertEquals(20.0, new Rectangle(5, 5).getPerimeter(), EPS, "new Rectangle(5, 5).getPerimeter()");
        });

        test("getArea() for 3 x 4 and 5 x 5", 2, () -> {
            assertEquals(12.0, new Rectangle(3, 4).getArea(), EPS, "new Rectangle(3, 4).getArea()");
            assertEquals(25.0, new Rectangle(5, 5).getArea(), EPS, "new Rectangle(5, 5).getArea()");
        });

        test("decimal and zero sides", 1, () -> {
            Rectangle r = new Rectangle(2.5, 1.5);
            assertEquals(8.0, r.getPerimeter(), EPS, "new Rectangle(2.5, 1.5).getPerimeter()");
            assertEquals(3.75, r.getArea(), EPS, "new Rectangle(2.5, 1.5).getArea()");
            Rectangle z = new Rectangle(0, 7);
            assertEquals(14.0, z.getPerimeter(), EPS, "new Rectangle(0, 7).getPerimeter()");
            assertEquals(0.0, z.getArea(), EPS, "new Rectangle(0, 7).getArea()");
        });

        test("each object keeps its own width and height", 1, () -> {
            Rectangle a = new Rectangle(2, 3);
            Rectangle b = new Rectangle(10, 20);
            assertEquals(2.0, a.getWidth(), EPS, "first rectangle's width after creating a second one");
            assertEquals(3.0, a.getHeight(), EPS, "first rectangle's height after creating a second one");
            assertEquals(10.0, a.getPerimeter(), EPS, "first rectangle's perimeter");
            assertEquals(200.0, b.getArea(), EPS, "second rectangle's area");
        });

        test("instance variables are private and not static", 1, () -> {
            Field[] fields = Rectangle.class.getDeclaredFields();
            int instanceFields = 0;
            for (Field f : fields) {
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
            assertTrue(instanceFields > 0, "Rectangle should store width and height in instance variables");
        });

        test("100 random rectangles", 1, () -> {
            Random random = new Random(2026);
            for (int i = 0; i < 100; i++) {
                double w = random.nextInt(1000) / 10.0;
                double h = random.nextInt(1000) / 10.0;
                Rectangle r = new Rectangle(w, h);
                String name = "new Rectangle(" + w + ", " + h + ")";
                assertEquals(2 * (w + h), r.getPerimeter(), 1e-6, name + ".getPerimeter()");
                assertEquals(w * h, r.getArea(), 1e-6, name + ".getArea()");
            }
        });
    }
}
