/*
Problem: Print today's date in three formats:
dd/MM/yyyy, yyyy-MM-dd, and EEE, MMM dd, yyyy.
*/
package Java_Built_In_Functions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateFormatting {
    // Run the example and print its result.
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        // Each formatter changes how the same date is displayed.
        DateTimeFormatter first = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter second = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter third = DateTimeFormatter.ofPattern("EEE, MMM dd, yyyy", Locale.ENGLISH);

        System.out.println(today.format(first));
        System.out.println(today.format(second));
        System.out.println(today.format(third));
    }
}
