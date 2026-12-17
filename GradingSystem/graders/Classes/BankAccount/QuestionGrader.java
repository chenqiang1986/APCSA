import grading.GraderBase;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Random;

/** Grader for Questions/Classes/BankAccount.md */
public class QuestionGrader extends GraderBase {

    private static final double EPS = 1e-9;

    public static void main(String[] args) {
        new QuestionGrader().run();
    }

    @Override
    protected void tests() {
        test("constructor stores owner and balance", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            assertEquals("Ada", acct.getOwner(), "new BankAccount(\"Ada\", 100).getOwner()");
            assertEquals(100.0, acct.getBalance(), EPS, "new BankAccount(\"Ada\", 100).getBalance()");
        });

        test("deposit() adds to the balance", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            acct.deposit(50);
            assertEquals(150.0, acct.getBalance(), EPS, "balance 100, after deposit(50)");
            acct.deposit(0.25);
            assertEquals(150.25, acct.getBalance(), EPS, "balance 150, after deposit(0.25)");
        });

        test("deposit() ignores zero and negative amounts", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            acct.deposit(0);
            assertEquals(100.0, acct.getBalance(), EPS, "balance 100, after deposit(0)");
            acct.deposit(-20);
            assertEquals(100.0, acct.getBalance(), EPS, "balance 100, after deposit(-20)");
        });

        test("withdraw() subtracts and returns true", 2, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            assertTrue(acct.withdraw(30), "balance 100: withdraw(30) should return true");
            assertEquals(70.0, acct.getBalance(), EPS, "balance 100, after withdraw(30)");
        });

        test("withdraw() refuses more than the balance", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            assertFalse(acct.withdraw(100.5), "balance 100: withdraw(100.5) should return false");
            assertEquals(100.0, acct.getBalance(), EPS, "balance 100, after refused withdraw(100.5)");
        });

        test("withdraw() refuses zero and negative amounts", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            assertFalse(acct.withdraw(0), "balance 100: withdraw(0) should return false");
            assertFalse(acct.withdraw(-10), "balance 100: withdraw(-10) should return false");
            assertEquals(100.0, acct.getBalance(), EPS, "balance 100, after refused withdraw(0) and withdraw(-10)");
        });

        test("withdraw() allows taking the entire balance", 1, () -> {
            BankAccount acct = new BankAccount("Ada", 100);
            assertTrue(acct.withdraw(100), "balance 100: withdraw(100) should return true");
            assertEquals(0.0, acct.getBalance(), EPS, "balance 100, after withdraw(100)");
        });

        test("private, non-static fields; objects are independent", 1, () -> {
            int instanceFields = 0;
            for (Field f : BankAccount.class.getDeclaredFields()) {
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
            assertTrue(instanceFields > 0, "BankAccount should store owner and balance in instance variables");

            BankAccount a = new BankAccount("Ada", 100);
            BankAccount b = new BankAccount("Alan", 20);
            b.deposit(5);
            assertEquals("Ada", a.getOwner(), "first account's owner after creating a second one");
            assertEquals(100.0, a.getBalance(), EPS, "first account's balance after depositing into the second one");
            assertEquals("Alan", b.getOwner(), "second account's owner");
            assertEquals(25.0, b.getBalance(), EPS, "second account's balance");
        });

        test("200 random deposits and withdrawals on one account", 1, () -> {
            Random random = new Random(2026);
            // Whole-dollar amounts, so the expected balance is exact.
            double expected = 500;
            BankAccount acct = new BankAccount("Grace", expected);
            for (int i = 1; i <= 200; i++) {
                int amount = random.nextInt(450) - 50;
                String step = "step " + i + ", balance " + expected + ": ";
                if (random.nextBoolean()) {
                    acct.deposit(amount);
                    if (amount > 0) {
                        expected += amount;
                    }
                    step += "deposit(" + amount + ")";
                } else {
                    boolean ok = amount > 0 && amount <= expected;
                    step += "withdraw(" + amount + ")";
                    assertEquals(ok, acct.withdraw(amount), step + " return value");
                    if (ok) {
                        expected -= amount;
                    }
                }
                assertEquals(expected, acct.getBalance(), EPS, step + " balance afterward");
            }
        });
    }
}
