/*
 * Problem: Search a target in a rotated sorted array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class SearchRotatedSortedArray {
    public static void main(String[] args) {
        int[] values = {7, 8, 1, 2, 3, 4, 5};
        int target = 3, low = 0, high = values.length - 1, answer = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (values[mid] == target) { answer = mid; break; }
            // At least one half is still sorted.
            if (values[low] <= values[mid]) {
                if (target >= values[low] && target < values[mid]) { high = mid - 1; }
                else { low = mid + 1; }
            } else {
                if (target > values[mid] && target <= values[high]) { low = mid + 1; }
                else { high = mid - 1; }
            }
        }
        System.out.println("Index: " + answer);
    }
}
