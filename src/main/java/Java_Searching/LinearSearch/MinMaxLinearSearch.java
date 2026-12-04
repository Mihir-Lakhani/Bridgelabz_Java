/*
 * Problem: Find the smallest and largest numbers in an array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class MinMaxLinearSearch {
    public static void main(String[] args) {
        int[] values = {8, 3, 10, 5};
        int min = values[0], max = values[0];
        // Compare each value with the current smallest and largest.
        for (int value : values) {
            if (value < min) { min = value; }
            if (value > max) { max = value; }
        }
        System.out.println("Min: " + min + ", Max: " + max);
    }
}
