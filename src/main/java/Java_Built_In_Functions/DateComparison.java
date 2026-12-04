/*
Problem: Read two dates and tell whether the first date
is before, after, or equal to the second date.
*/
package Java_Built_In_Functions;

import java.time.LocalDate;
import java.util.Scanner;

public class DateComparison {
    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner scanner = new Scanner(System.in);
        System.out.print("First date (yyyy-MM-dd): ");
        LocalDate first = LocalDate.parse(scanner.nextLine());
        System.out.print("Second date (yyyy-MM-dd): ");
        LocalDate second = LocalDate.parse(scanner.nextLine());

        // Compare dates using the methods provided by LocalDate.
        if (first.isBefore(second)) {
            System.out.println("The first date is before the second date.");
        } else if (first.isAfter(second)) {
            System.out.println("The first date is after the second date.");
        } else {
            System.out.println("Both dates are equal.");
        }
    }
}
