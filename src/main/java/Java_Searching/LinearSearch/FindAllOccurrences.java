/*
 * Problem: Print every index where a target occurs.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class FindAllOccurrences {
    public static void main(String[] args) {
        int[] values = {4, 6, 4, 8, 4};
        int target = 4;
        // Visit every index, including those after the first match.
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { System.out.println("Found at: " + i); }
        }
    }
}
