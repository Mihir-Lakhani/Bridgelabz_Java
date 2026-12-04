/*
 * Problem: Search for a number in an unsorted array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class SearchElement {
    public static void main(String[] args) {
        int[] values = {9, 2, 6, 1};
        int target = 6, index = -1;
        // Stop when the number is found.
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { index = i; break; }
        }
        System.out.println("Index: " + index);
    }
}
