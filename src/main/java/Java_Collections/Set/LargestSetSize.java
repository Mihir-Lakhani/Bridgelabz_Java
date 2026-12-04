/*
 * Problem: Find which of two sets has more values.
 * Run the example and print the result.
 */
package Java_Collections.Set;

import java.util.*;

public class LargestSetSize {
    public static void main(String[] args) {
        Set<Integer> first = new HashSet<>(Arrays.asList(1, 2, 3));
        Set<Integer> second = new HashSet<>(Arrays.asList(4, 5));
        // size counts unique values in each set.
        System.out.println(first.size() > second.size() ? "First" : "Second");
    }
}
