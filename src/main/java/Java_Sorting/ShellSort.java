/*
 * Problem: Sort numbers using gaps that become smaller.
 * Run the example and print the result.
 */
package Java_Sorting;

import java.util.Arrays;

public class ShellSort {
    public static void main(String[] args) {
        int[] values = {9, 1, 8, 2, 7, 3};
        // Start by comparing items far apart.
        for (int gap = values.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < values.length; i++) {
                int item = values[i], j = i;
                while (j >= gap && values[j - gap] > item) {
                    values[j] = values[j - gap];
                    j -= gap;
                }
                values[j] = item;
            }
        }
        System.out.println(Arrays.toString(values));
    }
}
