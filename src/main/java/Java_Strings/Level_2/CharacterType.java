/*
Problem: Check each character and identify its type.
Input: Values entered by the user.
Work: Go through the values one step at a time.
Result: The answer is printed in the console.
*/

import java.util.Scanner;

public class CharacterType {
    static String check(char ch) {
        char temp = ch;
        if (temp >= 'A' && temp <= 'Z') temp = (char) (temp + 32);

        if (temp == 'a' || temp == 'e' || temp == 'i'
                || temp == 'o' || temp == 'u') {
            return "Vowel";
        }

        if (temp >= 'a' && temp <= 'z') return "Consonant";
        return "Not a Letter";
    }

    // Find types.
    static String[][] findTypes(String text) {
        String[][] data = new String[text.length()][2];

        // Go through the items one at a time.
        for (int i = 0; i < text.length(); i++) {
            data[i][0] = String.valueOf(text.charAt(i));
            data[i][1] = check(text.charAt(i));
        }
        return data;
    }

    static void show(String[][] data) {
        System.out.println("Character\tType");
        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i][0] + "\t\t" + data[i][1]);
        }
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        // Read input from the keyboard.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        show(findTypes(text));
        sc.close();
    }
}