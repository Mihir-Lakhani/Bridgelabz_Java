/*
 * Problem: Check that a password is at least eight characters.
 * Print whether the sample text matches.
 */
package Java_Regex;

public class PasswordLengthRule {
    public static void main(String[] args) {
        String value = "abc12345";
        // matches checks the whole text against the pattern.
        boolean valid = value.matches(".{8,}");
        System.out.println(valid);
    }
}
