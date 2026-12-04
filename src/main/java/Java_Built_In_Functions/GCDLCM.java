/*
Problem: Read two integers and find their greatest common
divisor and least common multiple using separate methods.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class GCDLCM {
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

    public static long lcm(long first, long second) {
        if (first == 0 || second == 0) {
            return 0;
        }
        return Math.abs((first / gcd(first, second)) * second);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        long first = scanner.nextLong();
        long second = scanner.nextLong();
        System.out.println("GCD: " + gcd(first, second));
        System.out.println("LCM: " + lcm(first, second));
    }
}
