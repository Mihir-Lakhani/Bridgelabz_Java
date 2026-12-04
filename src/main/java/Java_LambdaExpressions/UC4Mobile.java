/*
 * Problem: Check a mobile number with country code 91.
 * Use a lambda to test the sample value.
 */
package Java_LambdaExpressions;

import java.util.function.Predicate;

public class UC4Mobile {
    public static void main(String[] args) {
        Predicate<String> valid = value -> value.matches("91 [6-9][0-9]{9}");
        // The predicate returns true when the text follows the rule.
        System.out.println(valid.test("91 9876543210"));
    }
}
