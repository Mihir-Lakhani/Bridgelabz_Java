/*
 * Problem: Find the floor and ceiling of a number in a sorted array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class FloorAndCeil {
    public static void main(String[] args) {
        int[] values = {2, 4, 7, 9};
        int target = 6, low = 0, high = values.length - 1;
        int floor = -1, ceil = -1;
        // Move the search limits after comparing the middle value.
        while (low <= high) {
            int mid = (low + high) / 2;
            if (values[mid] <= target) { floor = values[mid]; low = mid + 1; }
            else { ceil = values[mid]; high = mid - 1; }
        }
        // Floor is below the target; ceiling is above it.
        System.out.println("Floor: " + floor + ", Ceil: " + ceil);
    }
}
