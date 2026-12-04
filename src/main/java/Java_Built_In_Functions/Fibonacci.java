/*
Problem: Read a number of terms and print that many numbers
from the Fibonacci sequence.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class Fibonacci {
    public static void printSeries(int terms) {
        long first = 0;
        long second = 1;

        // Add the last two numbers to get the next one.
        for (int index = 0; index < terms; index++) {
            System.out.print(first + " ");
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("How many terms (1 to 93)? ");
        int terms = scanner.nextInt();
        if (terms < 1 || terms > 93) {
            System.out.println("Please enter 1 to 93 terms.");
            return;
        }
        printSeries(terms);
    }
}
