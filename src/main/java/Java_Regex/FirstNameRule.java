/*
 * Problem: Check a first name with a regular expression.
 * Print whether the sample text matches.
 */
package Java_Regex;

public class FirstNameRule {
    public static void main(String[] args) {
        String value = "Mihir";
        // matches checks the whole text against the pattern.
        boolean valid = value.matches("[A-Z][a-z]{2,}");
        System.out.println(valid);
    }
}
