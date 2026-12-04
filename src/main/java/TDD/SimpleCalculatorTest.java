package TDD;

/*
 * Problem: Test the addition and subtraction methods of SimpleCalculator.
 * Run this file to see whether the expected answers are returned.
 */
public class SimpleCalculatorTest {
    public static void main(String[] args) {
        SimpleCalculator calculator = new SimpleCalculator();

        // Test normal numbers, zero, and a negative answer.
        check(calculator.add(2, 3), 5);
        check(calculator.add(-2, 2), 0);
        check(calculator.subtract(8, 3), 5);
        check(calculator.subtract(3, 8), -5);

        System.out.println("All calculator tests passed.");
    }

    private static void check(int actual, int expected) {
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
