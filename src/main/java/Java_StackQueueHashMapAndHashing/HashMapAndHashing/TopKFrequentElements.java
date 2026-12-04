/*
 * Problem: Find the two most frequent values in an array.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.HashMap;

public class TopKFrequentElements {
    public static void main(String[] args) {
        int[] values = {1, 1, 2, 3, 3, 3};
        HashMap<Integer, Integer> counts = new HashMap<>();
        for (int value : values) { counts.put(value, counts.getOrDefault(value, 0) + 1); }
        for (int place = 0; place < 2; place++) {
            int bestValue = 0, bestCount = -1;
            // Pick the largest remaining count.
            for (int value : counts.keySet()) {
                if (counts.get(value) > bestCount) { bestValue = value; bestCount = counts.get(value); }
            }
            System.out.println(bestValue);
            counts.remove(bestValue);
        }
    }
}
