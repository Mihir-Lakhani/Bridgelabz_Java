/*
Problem: Use a regular expression to demonstrate password validation.
Input: Sample values created in the main method.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

package Java_Regex;

public class PasswordValidation {

    static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8 || password.matches(".*\\s+.*")) {
            return false;
        }

        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        int specialCharacters = 0;

        // Go through the items one at a time.
        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);
            if (!Character.isLetterOrDigit(character)) {
                specialCharacters++;
            }
        }

        return hasUppercase && hasDigit && specialCharacters == 1;
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        System.out.println(isValidPassword("Mango123!"));
        System.out.println(isValidPassword("mango123"));
        System.out.println(isValidPassword("Mango123!!"));
    }
}

