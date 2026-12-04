/*
 * Problem: Use a backup payment method when no primary method exists.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class IntelligentPaymentRoutingAndRecoveryEngine {
    public static void main(String[] args) {
        String primaryMethod = null;
        // A missing primary method falls back to UPI.
        String method = Optional.ofNullable(primaryMethod).orElse("UPI");
        System.out.println(method);
    }
}
