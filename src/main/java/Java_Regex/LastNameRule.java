/*
 * Problem: Check a last name with a regular expression.
 * Print whether the sample text matches.
 */
package Java_Regex;

public class LastNameRule {
    public static void main(String[] args) {
        String value = "Lakhani";
        // matches checks the whole text against the pattern.
        boolean valid = value.matches("[A-Z][a-z]{2,}");
        System.out.println(valid);
    }
}
