/*
Problem: Show how the calculation exception propagation case works in Java.
*/

package Java_ExceptionHandling;

public class CalculationExceptionPropagation {

    static int divide(int numerator, int denominator) throws CalculationException {
        // Handle zero separately.
        if (denominator == 0) {
            throw new CalculationException("Denominator cannot be zero");
        }
        return numerator / denominator;
    }

    // Calculate result.
    static int calculateResult(int numerator, int denominator) throws CalculationException {
        return divide(numerator, denominator);
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Run this work while handling possible errors.
        try {
            System.out.println(calculateResult(20, 0));
        // Handle the error and show what went wrong.
        } catch (CalculationException e) {
            System.out.println("Calculation failed: " + e.getMessage());
        }
    }
}

class CalculationException extends Exception {
    CalculationException(String message) {
        super(message);
    }
}
