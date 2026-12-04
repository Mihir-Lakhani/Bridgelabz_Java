/*
 * Problem: Check that text contains a digit
 * Print whether the sample text matches.
 */
package Java_Regex;

public class DigitRule {
    public static void main(String[] args) {
        String value = "room7";
        // matches checks the whole text against the pattern.
        boolean valid = value.matches(".*[0-9].*");
        System.out.println(valid);
    }
}
