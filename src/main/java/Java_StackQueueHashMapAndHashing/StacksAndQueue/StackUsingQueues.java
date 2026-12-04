/*
 * Problem: Push and pop stack values using one queue.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.StacksAndQueue;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        for (int number : new int[]{10, 20, 30}) {
            queue.add(number);
            // Rotate old items behind the new one.
            for (int i = 1; i < queue.size(); i++) { queue.add(queue.remove()); }
        }
        System.out.println("Popped: " + queue.remove());
        System.out.println("Popped: " + queue.remove());
    }
}
