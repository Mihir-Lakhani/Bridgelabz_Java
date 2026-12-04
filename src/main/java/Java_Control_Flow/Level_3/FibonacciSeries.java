/*
 * Problem: Print the first ten Fibonacci numbers.
 * Each new number is the sum of the previous two.
 */
package Java_Control_Flow.Level_3;

public class FibonacciSeries {
    public static void main(String[] args) {
        int first = 0, second = 1;
        // Update both earlier values after printing.
        for (int i = 0; i < 10; i++) {
            System.out.println(first);
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
