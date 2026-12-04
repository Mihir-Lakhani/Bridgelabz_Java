/*
 * Problem: Count the checks needed to find a target by linear search.
 * Print the result for a small example.
 */
package Java_Complexity;


public class SearchTargetInLargeDataset {
    public static void main(String[] args) {
        int[] values = new int[1000];
        for (int i = 0; i < values.length; i++) { values[i] = i; }
        int target = 999, checks = 0;
        // A target at the end needs every item to be checked.
        for (int value : values) {
            checks++;
            if (value == target) { break; }
        }
        System.out.println("Checks: " + checks);
    }
}
