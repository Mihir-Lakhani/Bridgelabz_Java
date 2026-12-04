/*
 * Problem: Check that text contains an uppercase letter
 * Print whether the sample text matches.
 */
package Java_Regex;

public class UppercaseRule {
    public static void main(String[] args) {
        String value = "Hello";
        // matches checks the whole text against the pattern.
        boolean valid = value.matches(".*[A-Z].*");
        System.out.println(valid);
    }
}
