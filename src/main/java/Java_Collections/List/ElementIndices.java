/*
 * Problem: Print every index of a chosen list value.
 * Run the example and print the result.
 */
package Java_Collections.List;

import java.util.*;

public class ElementIndices {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Ravi", "Asha");
        // An index loop lets us print positions.
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equals("Asha")) { System.out.println(i); }
        }
    }
}
