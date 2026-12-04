/*
 * Problem: Calculate the days in an approved leave period.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LeaveManagement {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2026, 12, 10);
        LocalDate end = LocalDate.of(2026, 12, 12);
        // Add one because both start and end dates are leave days.
        System.out.println(ChronoUnit.DAYS.between(start, end) + 1);
    }
}
