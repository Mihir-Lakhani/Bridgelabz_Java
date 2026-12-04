/*
 * Problem: Sort nonnegative integers one digit at a time.
 * Run the example and print the result.
 */
package Java_Sorting;

import java.util.Arrays;

public class RadixSort {
    static void sortByDigit(int[] values, int place) {
        int[] count = new int[10], output = new int[values.length];
        for (int value : values) { count[(value / place) % 10]++; }
        for (int i = 1; i < 10; i++) { count[i] += count[i - 1]; }
        // Fill from the back to keep equal digits in their earlier order.
        for (int i = values.length - 1; i >= 0; i--) {
            int digit = (values[i] / place) % 10;
            output[--count[digit]] = values[i];
        }
        System.arraycopy(output, 0, values, 0, values.length);
    }
    public static void main(String[] args) {
        int[] values = {42, 3, 15, 7, 120};
        int max = 0;
        for (int value : values) { if (value > max) { max = value; } }
        // Ones, tens, then hundreds.
        for (int place = 1; max / place > 0; place *= 10) { sortByDigit(values, place); }
        System.out.println(Arrays.toString(values));
    }
}
