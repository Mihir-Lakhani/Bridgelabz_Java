/*
 * Problem: Find the arrival time after a train journey.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDateTime;

public class RailwayReservation {
    public static void main(String[] args) {
        LocalDateTime departure = LocalDateTime.of(2026, 12, 4, 21, 0);
        // plusHours handles crossing midnight.
        System.out.println("Arrival: " + departure.plusHours(8));
    }
}
