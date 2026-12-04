/*
 * Problem: Compare the number of checks made by linear and binary search.
 * Print the result for a small example.
 */
package Java_Complexity;


public class BinarySearchVsLinearSearch {
    public static void main(String[] args) {
        int[] values = {1, 3, 5, 7, 9, 11, 13, 15};
        int target = 13, linearChecks = 0, binaryChecks = 0;
        for (int value : values) {
            linearChecks++;
            if (value == target) { break; }
        }
        int low = 0, high = values.length - 1;
        // Binary search uses the sorted order to discard half the range.
        while (low <= high) {
            binaryChecks++;
            int mid = (low + high) / 2;
            if (values[mid] == target) { break; }
            if (values[mid] < target) { low = mid + 1; } else { high = mid - 1; }
        }
        System.out.println("Linear checks: " + linearChecks);
        System.out.println("Binary checks: " + binaryChecks);
    }
}
