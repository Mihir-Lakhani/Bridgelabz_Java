/*
 * Problem: Use a second hotel when the first choice is missing.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class IntelligentHotelBookingFallbackEngine {
    public static void main(String[] args) {
        String firstChoice = null;
        // orElse gives a simple backup value.
        String hotel = Optional.ofNullable(firstChoice).orElse("City Hotel");
        System.out.println(hotel);
    }
}
