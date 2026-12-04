/*
 * Problem: Find the next monthly bill date.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDate;

public class SubscriptionBilling {
    public static void main(String[] args) {
        LocalDate firstBill = LocalDate.of(2026, 12, 4);
        // Add one month for the next payment.
        System.out.println("Next bill: " + firstBill.plusMonths(1));
    }
}
