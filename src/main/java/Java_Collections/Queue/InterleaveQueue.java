/*
 * Problem: Alternate values from the two halves of a queue.
 * Run the example and print the result.
 */
package Java_Collections.Queue;

import java.util.*;

public class InterleaveQueue {
    public static void main(String[] args) {
        Queue<Integer> first = new LinkedList<>(Arrays.asList(1, 2, 3));
        Queue<Integer> second = new LinkedList<>(Arrays.asList(4, 5, 6));
        Queue<Integer> result = new LinkedList<>();
        // Take one value from each half.
        while (!first.isEmpty()) { result.add(first.remove()); result.add(second.remove()); }
        System.out.println(result);
    }
}
