/*
 * Problem: Count days until an event.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EventCountdown {
    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 12, 4);
        LocalDate event = LocalDate.of(2026, 12, 20);
        // Count the whole days between the two dates.
        System.out.println(ChronoUnit.DAYS.between(today, event));
    }
}
