/*
 * Problem: Find the single value when all other sorted values appear twice.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class SingleElementSortedArray {
    public static void main(String[] args) {
        int[] values = {1, 1, 2, 2, 4, 6, 6};
        int low = 0, high = values.length - 1;
        while (low < high) {
            int mid = (low + high) / 2;
            if (mid % 2 == 1) { mid--; }
            // Matching pairs begin at even indexes before the single value.
            if (values[mid] == values[mid + 1]) { low = mid + 2; }
            else { high = mid; }
        }
        System.out.println("Single value: " + values[low]);
    }
}
