/*
 * Problem: Check whether a number is prime.
 * A prime number has no divisors other than one and itself.
 */
package Java_Control_Flow.Level_3;

public class PrimeNumber {
    public static void main(String[] args) {
        int number = 29;
        boolean prime = number > 1;
        // A divisor at most the square root is enough to reject it.
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) { prime = false; break; }
        }
        System.out.println(prime ? "Prime" : "Not prime");
    }
}
