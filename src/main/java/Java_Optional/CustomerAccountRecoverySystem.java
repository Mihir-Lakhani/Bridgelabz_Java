/*
 * Problem: Use a saved email or a fallback message.
 * Show how Optional handles a value that may be missing.
 */
package Java_Optional;

import java.util.Optional;

public class CustomerAccountRecoverySystem {
    public static void main(String[] args) {
        String email = null;
        // ofNullable makes an empty Optional for null.
        Optional<String> savedEmail = Optional.ofNullable(email);
        System.out.println(savedEmail.orElse("No recovery email saved"));
    }
}
