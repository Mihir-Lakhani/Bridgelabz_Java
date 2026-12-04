/*
 * Problem: Find a student by ID using a list and a map.
 * Print the result for a small example.
 */
package Java_Complexity;

import java.util.ArrayList;
import java.util.HashMap;

public class HashMapVsArrayListSearch {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Asha"); names.add("Ravi");
        HashMap<Integer, String> byId = new HashMap<>();
        byId.put(1, "Asha"); byId.put(2, "Ravi");
        // The list needs a scan to find a matching name.
        System.out.println("List has Ravi: " + names.contains("Ravi"));
        // The map uses the ID as its lookup key.
        System.out.println("ID 2: " + byId.get(2));
    }
}
