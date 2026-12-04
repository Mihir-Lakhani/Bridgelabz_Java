/*
Problem: Read a date. Add 7 days, 1 month, and 2 years.
Then subtract 3 weeks and print the final date.
*/
package Java_Built_In_Functions;

import java.time.LocalDate;
import java.util.Scanner;

public class DateArithmetic {
    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        // LocalDate returns a new date after each change.
        date = date.plusDays(7);
        date = date.plusMonths(1);
        date = date.plusYears(2);
        date = date.minusWeeks(3);

        System.out.println("Final date: " + date);
    }
}
