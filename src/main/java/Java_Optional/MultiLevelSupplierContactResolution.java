/*
 * Problem: Use a supplier phone number when available.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class MultiLevelSupplierContactResolution {
    public static void main(String[] args) {
        String phone = "9876543210";
        Optional<String> contact = Optional.ofNullable(phone);
        // Print the fallback if no phone number was saved.
        System.out.println(contact.orElse("Contact unavailable"));
    }
}
