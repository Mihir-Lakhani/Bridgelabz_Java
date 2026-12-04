/*
 * Problem: Check whether two sets share no elements.
 * Run the example and print the result.
 */
package Java_Collections.Set;

import java.util.*;

public class DisjointSets {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>(Arrays.asList(1, 2));
        Set<Integer> second = new HashSet<>(Arrays.asList(3, 4));
        // A copy can be changed without changing the original.
        Set<Integer> common = new HashSet<>(first);
        common.retainAll(second);
        System.out.println(common.isEmpty());
    }
}
