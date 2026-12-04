/*
 * Problem: Find the first index of a character in a string.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class SearchCharacterInString {
    public static void main(String[] args) {
        String word = "bridgelabz";
        char target = 'l';
        int index = -1;
        // Read characters from left to right.
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == target) { index = i; break; }
        }
        System.out.println("Index: " + index);
    }
}
