/*
 * Problem: Convert a UTC meeting time to India time.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.*;

public class MeetingScheduler {
    public static void main(String[] args) {
        ZonedDateTime utc = ZonedDateTime.of(2026, 12, 4, 10, 0, 0, 0, ZoneId.of("UTC"));
        // The instant stays the same when the time zone changes.
        System.out.println(utc.withZoneSameInstant(ZoneId.of("Asia/Kolkata")));
    }
}
