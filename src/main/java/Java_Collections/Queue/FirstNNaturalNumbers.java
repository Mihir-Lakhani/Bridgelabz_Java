/*
 * Problem: Put the first five natural numbers into a queue.
 * Run the example and print the result.
 */
package Java_Collections.Queue;

import java.util.*;

public class FirstNNaturalNumbers {
    public static void main(String[] args) {
        Queue<Integer> numbers = new LinkedList<>();
        // Add numbers in order.
        for (int i = 1; i <= 5; i++) { numbers.add(i); }
        while (!numbers.isEmpty()) { System.out.println(numbers.remove()); }
    }
}
