/*
 * Problem: Calculate a flight's arrival time.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDateTime;

public class FlightSchedule {
    public static void main(String[] args) {
        LocalDateTime departure = LocalDateTime.of(2026, 12, 4, 10, 0);
        // Add the travel time to departure.
        System.out.println("Arrival: " + departure.plusHours(2).plusMinutes(30));
    }
}
