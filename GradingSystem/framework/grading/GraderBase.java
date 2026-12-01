package grading;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Base class for every question grader.
 *
 * A grader lives in GradingSystem/graders/<QuestionPath>/QuestionGrader.java,
 * extends this class, and registers tests inside {@link #tests()}:
 *
 * <pre>
 * public class QuestionGrader extends GraderBase {
 *     public static void main(String[] args) { new QuestionGrader().run(); }
 *
 *     protected void tests() {
 *         test("add(1, 2) returns 3", 2, () -> assertEquals(3, Calculator.add(1, 2)));
 *     }
 * }
 * </pre>
 *
 * Each test runs on its own thread with a timeout, so an infinite loop or a
 * crash in student code only fails that one test. Anything the student code
 * prints is captured, so it cannot mess up the report.
 */
public abstract class GraderBase {

    /** A test body. May throw anything; any throwable fails the test. */
    @FunctionalInterface
    public interface TestBody {
        void run() throws Throwable;
    }

    public static final long DEFAULT_TIMEOUT_MS = 2000;

    private final PrintStream out = System.out;
    private final PrintStream err = System.err;
    private final InputStream in = System.in;

    private int earned = 0;
    private int total = 0;
    private int passedCount = 0;
    private int testCount = 0;

    /** Register and run all tests by calling {@link #test}. */
    protected abstract void tests();

    /** Run all tests, print the report, write the result file and exit. */
    public final void run() {
        out.println("Grader: " + getClass().getName());
        out.println();
        try {
            tests();
        } catch (Throwable t) {
            out.println("[ERROR] Grader crashed: " + describe(t));
        }
        out.println();
        out.printf("Passed %d/%d tests. Score: %d/%d%n", passedCount, testCount, earned, total);
        writeResultFile();
        out.flush();
        // Exit explicitly so threads left running by student code can't keep the JVM alive.
        Runtime.getRuntime().halt(0);
    }

    // ------------------------------------------------------------------ tests

    protected final void test(String name, int points, TestBody body) {
        test(name, points, DEFAULT_TIMEOUT_MS, body);
    }

    protected final void test(String name, int points, long timeoutMs, TestBody body) {
        testCount++;
        total += points;

        AtomicReference<Throwable> failure = new AtomicReference<>();
        PrintStream sink = new PrintStream(new ByteArrayOutputStream(), true);
        System.setOut(sink);
        System.setErr(sink);

        Thread worker = new Thread(() -> {
            try {
                body.run();
            } catch (Throwable t) {
                failure.set(t);
            }
        }, "test-" + testCount);
        worker.setDaemon(true);
        worker.start();

        boolean timedOut = false;
        try {
            worker.join(timeoutMs);
            timedOut = worker.isAlive();
        } catch (InterruptedException e) {
            timedOut = true;
        } finally {
            System.setOut(out);
            System.setErr(err);
            System.setIn(in);
        }

        String message;
        if (timedOut) {
            message = "Timed out after " + timeoutMs + " ms (infinite loop?)";
        } else if (failure.get() != null) {
            message = describe(failure.get());
        } else {
            message = null;
        }

        if (message == null) {
            passedCount++;
            earned += points;
            out.printf("[PASS] %s  (%d/%d)%n", name, points, points);
        } else {
            out.printf("[FAIL] %s  (0/%d)%n", name, points);
            for (String line : message.split("\n")) {
                out.println("       " + line);
            }
        }
    }

    // ------------------------------------------------------------- assertions

    protected static void assertEquals(Object expected, Object actual) {
        assertEquals(expected, actual, null);
    }

    protected static void assertEquals(Object expected, Object actual, String context) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(prefix(context) + "expected: " + show(expected) + " but was: " + show(actual));
        }
    }

    protected static void assertEquals(long expected, long actual) {
        assertEquals(expected, actual, null);
    }

    protected static void assertEquals(long expected, long actual, String context) {
        if (expected != actual) {
            throw new AssertionError(prefix(context) + "expected: " + expected + " but was: " + actual);
        }
    }

    protected static void assertEquals(double expected, double actual, double tolerance) {
        assertEquals(expected, actual, tolerance, null);
    }

    protected static void assertEquals(double expected, double actual, double tolerance, String context) {
        if (Double.isNaN(actual) || Math.abs(expected - actual) > tolerance) {
            throw new AssertionError(prefix(context) + "expected: " + expected + " (±" + tolerance + ") but was: " + actual);
        }
    }

    protected static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    protected static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }

    protected static void fail(String message) {
        throw new AssertionError(message);
    }

    /** Asserts that body throws an exception of the given type (or a subclass). */
    protected static void assertThrows(Class<? extends Throwable> type, TestBody body) {
        try {
            body.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) {
                return;
            }
            throw new AssertionError("expected " + type.getSimpleName() + " but got " + describe(t));
        }
        throw new AssertionError("expected " + type.getSimpleName() + " to be thrown, but nothing was thrown");
    }

    // ------------------------------------------------- console I/O helpers

    /** Runs body and returns everything it printed to System.out. */
    protected static String captureOutput(TestBody body) throws Throwable {
        return runWithInput(null, body);
    }

    /**
     * Runs body with System.in replaced by the given text (null = leave as is)
     * and returns everything it printed to System.out. Use this to test
     * programs that read from a Scanner.
     */
    protected static String runWithInput(String input, TestBody body) throws Throwable {
        PrintStream oldOut = System.out;
        InputStream oldIn = System.in;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            if (input != null) {
                System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            }
            System.setOut(new PrintStream(buffer, true, "UTF-8"));
            body.run();
        } finally {
            System.out.flush();
            System.setOut(oldOut);
            System.setIn(oldIn);
        }
        return buffer.toString("UTF-8");
    }

    // ---------------------------------------------------------------- helpers

    private static String prefix(String context) {
        return context == null ? "" : context + ": ";
    }

    private static String show(Object o) {
        return o instanceof String ? "\"" + o + "\"" : String.valueOf(o);
    }

    private static String describe(Throwable t) {
        if (t instanceof AssertionError && t.getMessage() != null) {
            return t.getMessage();
        }
        StringBuilder sb = new StringBuilder("Threw " + t);
        StackTraceElement[] trace = t.getStackTrace();
        for (int i = 0; i < Math.min(5, trace.length); i++) {
            String frame = trace[i].toString();
            if (frame.startsWith("grading.") || frame.startsWith("java.lang.Thread")) {
                break;
            }
            sb.append("\n  at ").append(frame);
        }
        return sb.toString();
    }

    private void writeResultFile() {
        String path = System.getProperty("grading.resultFile");
        if (path == null) {
            return;
        }
        try {
            Files.write(Paths.get(path), (earned + " " + total + "\n").getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            out.println("[ERROR] Could not write result file: " + e);
        }
    }
}
