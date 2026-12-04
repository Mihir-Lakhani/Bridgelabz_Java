/*
 * Problem: Count subarrays whose sum is zero.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.HashMap;

public class ZeroSumSubarrays {
    public static void main(String[] args) {
        int[] values = {1, -1, 2, -2};
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);
        int sum = 0, count = 0;
        for (int value : values) {
            sum += value;
            // Equal prefix sums leave zero between them.
            count += seen.getOrDefault(sum, 0);
            seen.put(sum, seen.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Zero-sum subarrays: " + count);
    }
}
