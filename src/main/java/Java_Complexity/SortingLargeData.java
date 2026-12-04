/*
 * Problem: Sort numbers and show the result.
 * Print the result for a small example.
 */
package Java_Complexity;

import java.util.Arrays;

public class SortingLargeData {
    public static void main(String[] args) {
        int[] values = {9, 1, 7, 3, 5};
        // The library sort is better suited to large input than a simple bubble sort.
        Arrays.sort(values);
        System.out.println(Arrays.toString(values));
    }
}
