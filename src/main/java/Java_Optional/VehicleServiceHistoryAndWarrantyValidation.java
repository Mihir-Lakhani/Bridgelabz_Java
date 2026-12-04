/*
 * Problem: Use service history only when it is available.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class VehicleServiceHistoryAndWarrantyValidation {
    public static void main(String[] args) {
        String lastService = "2026-11-01";
        Optional<String> history = Optional.ofNullable(lastService);
        // The message explains when no service entry exists.
        System.out.println(history.orElse("No service record"));
    }
}
