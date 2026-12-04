/*
 * Problem: Remove the item at a given list position.
 * Run the example and print the result.
 */
package Java_Collections.List;

import java.util.*;

public class RemoveAtIndex {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Asha", "Ravi", "Mihir"));
        // Remove the second item.
        names.remove(1);
        System.out.println(names);
    }
}
