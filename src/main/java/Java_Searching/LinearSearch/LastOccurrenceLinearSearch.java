/*
 * Problem: Find the last index of a target value.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class LastOccurrenceLinearSearch {
    public static void main(String[] args) {
        int[] values = {3, 7, 3, 9};
        int target = 3, last = -1;
        // Update the index whenever the target appears.
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) { last = i; }
        }
        System.out.println("Last index: " + last);
    }
}
