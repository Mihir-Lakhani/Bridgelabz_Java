/*
Problem: Read a number and check whether it is prime.
Use a separate method for the prime check.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class PrimeNumberChecker {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        // A factor larger than the square root has a smaller partner.
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            // Check whether the number divides evenly.
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        System.out.println(isPrime(number) ? "Prime" : "Not prime");
    }
}
