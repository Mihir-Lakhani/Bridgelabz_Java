/*
 * Problem: Find where a target belongs in a sorted array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class SearchInsertPosition {
    public static void main(String[] args) {
        int[] values = {1, 3, 5, 7};
        int target = 4, low = 0, high = values.length - 1;
        // Keep the first possible insertion position in low.
        while (low <= high) {
            int mid = (low + high) / 2;
            if (values[mid] < target) { low = mid + 1; }
            else { high = mid - 1; }
        }
        System.out.println("Insert at index: " + low);
    }
}
