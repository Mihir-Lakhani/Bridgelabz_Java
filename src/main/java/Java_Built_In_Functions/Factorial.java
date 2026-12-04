/*
Problem: Read a non-negative number and find its factorial
using a recursive method.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class Factorial {
    public static long factorial(int number) {
        // Zero and one both have factorial one.
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number from 0 to 20: ");
        int number = scanner.nextInt();

        // A long cannot hold factorials above 20 accurately.
        if (number < 0 || number > 20) {
            System.out.println("Please enter a number from 0 to 20.");
            return;
        }
        System.out.println("Factorial: " + factorial(number));
    }
}
