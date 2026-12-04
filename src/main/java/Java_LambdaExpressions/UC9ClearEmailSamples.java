/*
 * Problem: Check multiple email samples with one predicate.
 * Use a lambda to test the sample value.
 */
package Java_LambdaExpressions;

import java.util.function.Predicate;

public class UC9ClearEmailSamples {
    public static void main(String[] args) {
        Predicate<String> valid = value -> value.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
        // The predicate returns true when the text follows the rule.
        System.out.println(valid.test("mihir@example.com"));
    }
}
