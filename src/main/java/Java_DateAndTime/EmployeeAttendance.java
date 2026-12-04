/*
 * Problem: Find the minutes between check-in and check-out.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalTime;
import java.time.Duration;

public class EmployeeAttendance {
    public static void main(String[] args) {
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 30);
        // Duration gives the time worked in minutes.
        System.out.println(Duration.between(start, end).toMinutes());
    }
}
