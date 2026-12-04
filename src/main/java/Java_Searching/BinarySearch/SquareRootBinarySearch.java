/*
 * Problem: Find the integer square root using binary search.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class SquareRootBinarySearch {
    public static void main(String[] args) {
        int number = 30, low = 0, high = number, answer = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            // Use long so the square does not overflow an int.
            long square = (long) mid * mid;
            if (square <= number) { answer = mid; low = mid + 1; }
            else { high = mid - 1; }
        }
        System.out.println("Integer square root: " + answer);
    }
}
