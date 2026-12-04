/*
 * Problem: Remove a chosen value from a set.
 * Run the example and print the result.
 */
package Java_Collections.Set;

import java.util.*;

public class RemoveElementFromSet {
    public static void main(String[] args) {
        Set<String> colors = new HashSet<>(Arrays.asList("red", "blue", "green"));
        // remove returns true when the item existed.
        System.out.println(colors.remove("blue"));
        System.out.println(colors);
    }
}
