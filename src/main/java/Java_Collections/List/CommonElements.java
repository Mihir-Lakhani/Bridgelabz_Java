/*
 * Problem: Find the values shared by two lists.
 * Run the example and print the result.
 */
package Java_Collections.List;

import java.util.*;

public class CommonElements {
    public static void main(String[] args) {
        List<Integer> first = Arrays.asList(1, 2, 3);
        List<Integer> second = Arrays.asList(2, 3, 4);
        // Keep only values that occur in the second list.
        for (int value : first) { if (second.contains(value)) { System.out.println(value); } }
    }
}
