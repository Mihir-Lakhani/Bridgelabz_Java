/*
 * Problem: Build a long string with StringBuilder.
 * Print the result for a small example.
 */
package Java_Complexity;


public class StringConcatination {
    public static void main(String[] args) {
        StringBuilder result = new StringBuilder();
        // Append to the same builder instead of making a new String each time.
        for (int i = 1; i <= 5; i++) {
            result.append(i).append(' ');
        }
        System.out.println(result.toString().trim());
    }
}
