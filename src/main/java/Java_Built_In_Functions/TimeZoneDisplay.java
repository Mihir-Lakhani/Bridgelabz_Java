/*
Problem: Display the current time in GMT, India,
and Pacific time zones using ZonedDateTime.
*/
package Java_Built_In_Functions;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeZoneDisplay {
    public static void main(String[] args) {
        // ZoneId gives the correct offset for each location.
        System.out.println("GMT: " + ZonedDateTime.now(ZoneId.of("GMT")));
        System.out.println("IST: " + ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));
        System.out.println("Pacific: " + ZonedDateTime.now(ZoneId.of("America/Los_Angeles")));
    }
}
