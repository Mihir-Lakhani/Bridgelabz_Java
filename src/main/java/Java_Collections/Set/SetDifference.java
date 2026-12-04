/*
 * Problem: Find elements present in one set but not the other.
 * Run the example and print the result.
 */
package Java_Collections.Set;

import java.util.*;

public class SetDifference {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>(Arrays.asList(1, 2, 3));
        Set<Integer> second = new HashSet<>(Arrays.asList(2, 4));
        // Remove common values from a copy of the first set.
        first.removeAll(second);
        System.out.println(first);
    }
}
