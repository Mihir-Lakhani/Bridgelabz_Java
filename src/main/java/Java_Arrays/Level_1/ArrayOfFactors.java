/*
 * Problem: Read a natural number, store its factors in an array, and print them.
 * Stop when the input is zero or negative.
 */
package Java_Arrays.Level_1;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayOfFactors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = scanner.nextInt();
        if (number <= 0) {
            System.out.println("Please enter a natural number.");
            return;
        }

        // First count the factors so the array has the right size.
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) { count++; }
        }

        int[] factors = new int[count];
        int index = 0;
        // Store every factor in the array.
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) { factors[index++] = i; }
        }
        System.out.println(Arrays.toString(factors));
    }
}
