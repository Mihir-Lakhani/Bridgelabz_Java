/*
 * Problem: Create a movie show date and time.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDateTime;

public class MovieTicketBooking {
    public static void main(String[] args) {
        LocalDateTime show = LocalDateTime.of(2026, 12, 5, 18, 30);
        // A booking keeps both the day and the show time.
        System.out.println("Show: " + show);
    }
}
