/*
 * Problem: Check that a password has at least eight characters.
 * Use a lambda to test the sample value.
 */
package Java_LambdaExpressions;

import java.util.function.Predicate;

public class UC5PasswordRule1 {
    public static void main(String[] args) {
        Predicate<String> valid = value -> value.matches(".{8,}");
        // The predicate returns true when the text follows the rule.
        System.out.println(valid.test("Password1!"));
    }
}
