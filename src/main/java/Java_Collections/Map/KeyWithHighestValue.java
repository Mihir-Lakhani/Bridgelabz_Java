/*
Problem: Use a collection to solve the key with highest value problem.
*/

package Java_Collections.Map;

import java.util.*;

// Map 3: highest integer value; retain the first encountered key on ties.
public class KeyWithHighestValue {

    static String highestValueKey(Map<String, Integer> values) {
        String best = null;
        int maximum = Integer.MIN_VALUE;
        // Visit each entry in values.
        for (Map.Entry<String, Integer> entry : values.entrySet()) {
            if (best == null || entry.getValue() > maximum) {
                best = entry.getKey();
                maximum = entry.getValue();
            }
        }
        return best; // null for an empty map; input keys and values are non-null.
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        Map<String, Integer> values = new LinkedHashMap<>();
        values.put("A", 10);
        values.put("B", 20);
        values.put("C", 15);
        System.out.println(highestValueKey(values));
    }
}
