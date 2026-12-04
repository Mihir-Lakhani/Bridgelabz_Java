package TDD;

/*
 * Problem: Test the EvenNumberChecker with different kinds of numbers.
 * Run this file to see whether all checks pass.
 */
public class EvenNumberCheckerTest {
    public static void main(String[] args) {
        EvenNumberChecker checker = new EvenNumberChecker();

        // Compare each result with what we expect.
        check(checker.isEven(4), true);
        check(checker.isEven(7), false);
        check(checker.isEven(0), true);
        check(checker.isEven(-6), true);

        System.out.println("All even number tests passed.");
    }

    private static void check(boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
