/*
 * Problem: Find the factorial of a positive integer.
 * Multiply all numbers from one to the input number.
 */
package Java_Control_Flow.Level_3;

public class Factorial {
    public static void main(String[] args) {
        int number = 5, answer = 1;
        // Multiply one number at a time.
        for (int i = 2; i <= number; i++) { answer *= i; }
        System.out.println("Factorial: " + answer);
    }
}
