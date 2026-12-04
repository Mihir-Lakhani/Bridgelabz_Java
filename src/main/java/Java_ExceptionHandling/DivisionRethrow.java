/*
Problem: Show how division rethrow works with exception handling.
*/

package Java_ExceptionHandling;

public class DivisionRethrow {

    static int performDivision(int numerator, int denominator) {
        // Handle zero separately.
        if (denominator == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return numerator / denominator;
    }

    static int calculate(int numerator, int denominator) {
        // Run this work while handling possible errors.
        try {
            return performDivision(numerator, denominator);
        // Handle the error and show what went wrong.
        } catch (ArithmeticException e) {
            ArithmeticException error = new ArithmeticException("Division calculation failed");
            error.initCause(e);
            throw error;
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        try {
            System.out.println(calculate(10, 0));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
            System.out.println("Reason: " + e.getCause().getMessage());
        }
    }
}
