/*
 * Problem: Check a password length, uppercase letter, and digit.
 * Use a lambda to test the sample value.
 */
package Java_LambdaExpressions;

import java.util.function.Predicate;

public class UC7PasswordRule3 {
    public static void main(String[] args) {
        Predicate<String> valid = value -> value.matches("(?=.*[A-Z])(?=.*[0-9]).{8,}");
        // The predicate returns true when the text follows the rule.
        System.out.println(valid.test("Password1!"));
    }
}
