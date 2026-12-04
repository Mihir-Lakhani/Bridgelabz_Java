/*
 * Problem: Record a transaction time with LocalDateTime.
 * Print the result for a sample date or time.
 */
package Java_DateAndTime;

import java.time.LocalDateTime;

public class BankingAudit {
    public static void main(String[] args) {
        LocalDateTime transactionTime = LocalDateTime.of(2026, 12, 4, 10, 30);
        // Store the date and time of the sample transaction.
        System.out.println("Transaction: " + transactionTime);
    }
}
