/*
Problem: Read two integers and find their greatest common
divisor and least common multiple using separate methods.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class GCDLCM {
    // Find the greatest common divisor.
    public static long gcd(long first, long second) {
        first = Math.abs(first);
        second = Math.abs(second);
        // Keep dividing until the remainder becomes zero.
        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }

    // Find the least common multiple.
    public static long lcm(long first, long second) {
        // Handle zero separately.
        if (first == 0 || second == 0) {
            return 0;
        }
        return Math.abs((first / gcd(first, second)) * second);
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        long first = scanner.nextLong();
        long second = scanner.nextLong();
        System.out.println("GCD: " + gcd(first, second));
        System.out.println("LCM: " + lcm(first, second));
    }
}
