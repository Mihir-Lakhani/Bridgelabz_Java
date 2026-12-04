/*
 * Problem: Find the largest value in a queue.
 * Run the example and print the result.
 */
package Java_Collections.Queue;

import java.util.*;

public class MaxInQueue {
    public static void main(String[] args) {
        Queue<Integer> numbers = new LinkedList<>(Arrays.asList(4, 8, 2));
        int max = Integer.MIN_VALUE;
        // Compare every queued item without removing it.
        for (int number : numbers) { if (number > max) { max = number; } }
        System.out.println(max);
    }
}
