/*
 * Problem: Count how often a value occurs in an array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.LinearSearch;


public class CountElementFrequency {
    public static void main(String[] args) {
        int[] values = {2, 5, 2, 7, 2};
        int target = 2, count = 0;
        // Check each number because this array is not sorted.
        for (int value : values) {
            if (value == target) { count++; }
        }
        System.out.println("Count: " + count);
    }
}
