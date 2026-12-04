/*
 * Problem: Check whether a number equals the sum of its proper divisors.
 * Test the sample value 28.
 */
package Java_Control_Flow.Level_3;

public class PerfectNumber {
    public static void main(String[] args) {
        int number = 28, sum = 0;
        // Proper divisors are smaller than the number.
        for (int i = 1; i < number; i++) {
            if (number % i == 0) { sum += i; }
        }
        System.out.println(sum == number ? "Perfect number" : "Not perfect");
    }
}
