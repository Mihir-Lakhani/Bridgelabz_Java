/*
 * Problem: Find a map key from its value.
 * Run the example and print the result.
 */
package Java_Collections.Map;

import java.util.*;

public class KeyByValue {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(1, "Asha"); students.put(2, "Ravi");
        // Scan entries because a map normally looks up by key.
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            if (entry.getValue().equals("Ravi")) { System.out.println(entry.getKey()); }
        }
    }
}
