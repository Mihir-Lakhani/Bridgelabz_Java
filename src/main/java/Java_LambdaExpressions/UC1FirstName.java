/*
 * Problem: Check that a first name starts with a capital and has at least three letters.
 * Use a lambda to test the sample value.
 */
package Java_LambdaExpressions;

import java.util.function.Predicate;

public class UC1FirstName {
    public static void main(String[] args) {
        Predicate<String> valid = value -> value.matches("[A-Z][a-z]{2,}");
        // The predicate returns true when the text follows the rule.
        System.out.println(valid.test("Mihir"));
    }
}
