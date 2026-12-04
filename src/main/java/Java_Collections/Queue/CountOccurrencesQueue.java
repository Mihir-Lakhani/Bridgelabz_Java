/*
 * Problem: Count occurrences of a value in a queue.
 * Run the example and print the result.
 */
package Java_Collections.Queue;

import java.util.*;

public class CountOccurrencesQueue {
    public static void main(String[] args) {
        Queue<Integer> numbers = new LinkedList<>(Arrays.asList(2, 3, 2, 4));
        int count = 0;
        // Reading the queue with a for-each loop keeps its items.
        for (int number : numbers) { if (number == 2) { count++; } }
        System.out.println(count);
    }
}
