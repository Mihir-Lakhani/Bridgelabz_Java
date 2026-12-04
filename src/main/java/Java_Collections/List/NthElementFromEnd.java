/*
Problem: Use a collection to solve the nth element from end problem.
*/

package Java_Collections.List;

import java.util.*;

// List 5: find the Nth element from the end without size().
public class NthElementFromEnd {

    static <T> T nthFromEnd(LinkedList<T> list, int n) {
        if (n <= 0) return null;
        Iterator<T> leading = list.iterator();
        Iterator<T> following = list.iterator();
        // Try each value in the chosen range.
        for (int i = 0; i < n; i++) {
            if (!leading.hasNext()) return null;
            leading.next();
        }
        // Repeat until the stopping condition is reached.
        while (leading.hasNext()) {
            leading.next();
            following.next();
        }
        return following.next();
    }

    // Run the example and print its result.
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>(Arrays.asList("A", "B", "C", "D", "E"));
        System.out.println(nthFromEnd(list, 2));
    }
}
