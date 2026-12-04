/*
Problem: Read three numbers and use a method to find
the largest number.
*/
package Java_Built_In_Functions;

import java.util.Scanner;

public class MaximumOfThreeNumbers {
    public static int maximum(int first, int second, int third) {
        // Math.max compares two values at a time.
        return Math.max(Math.max(first, second), third);
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();
        System.out.println("Largest number: " + maximum(first, second, third));
    }
}
