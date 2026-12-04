/*
 * Problem: Find a customer's age in years.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDate;
import java.time.Period;

public class CustomerAgeVerification {
    public static void main(String[] args) {
        LocalDate birthDate = LocalDate.of(2000, 5, 10);
        LocalDate today = LocalDate.of(2026, 12, 4);
        // Period compares two calendar dates.
        System.out.println("Age: " + Period.between(birthDate, today).getYears());
    }
}
