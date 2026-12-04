/*
 * Problem: Sort numbers by passing through the array in both directions.
 * Run the example and print the result.
 */
package Java_Sorting;

import java.util.Arrays;

public class CocktailSort {
    public static void main(String[] args) {
        int[] values = {5, 1, 4, 2, 3};
        int start = 0, end = values.length - 1;
        while (start < end) {
            // Move the largest item to the right.
            for (int i = start; i < end; i++) {
                if (values[i] > values[i + 1]) {
                    int temp = values[i]; values[i] = values[i + 1]; values[i + 1] = temp;
                }
            }
            end--;
            // Move the smallest item to the left.
            for (int i = end; i > start; i--) {
                if (values[i] < values[i - 1]) {
                    int temp = values[i]; values[i] = values[i - 1]; values[i - 1] = temp;
                }
            }
            start++;
        }
        System.out.println(Arrays.toString(values));
    }
}
