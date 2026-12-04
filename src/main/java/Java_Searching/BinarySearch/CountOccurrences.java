/*
 * Problem: Count how many times a target occurs in a sorted array.
 * Use a small sample input and print the answer.
 */
package Java_Searching.BinarySearch;


public class CountOccurrences {
    static int first(int[] values, int target) {
        int low = 0, high = values.length - 1, answer = -1;
        // Repeat until the stopping condition is reached.
        while (low <= high) {
            int mid = (low + high) / 2;
            if (values[mid] >= target) { high = mid - 1; } else { low = mid + 1; }
            if (values[mid] == target) { answer = mid; }
        }
        return answer;
    }
    static int last(int[] values, int target) {
        int low = 0, high = values.length - 1, answer = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (values[mid] <= target) { low = mid + 1; } else { high = mid - 1; }
            if (values[mid] == target) { answer = mid; }
        }
        return answer;
    }
    // Run the example and print its result.
    public static void main(String[] args) {
        int[] values = {1, 2, 2, 2, 3};
        // The first and last positions give the count.
        int start = first(values, 2);
        System.out.println(start == -1 ? 0 : last(values, 2) - start + 1);
    }
}
