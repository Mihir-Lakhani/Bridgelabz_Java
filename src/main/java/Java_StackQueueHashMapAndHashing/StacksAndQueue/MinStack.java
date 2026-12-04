/*
 * Problem: Keep track of the smallest value while using a stack.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.StacksAndQueue;

import java.util.Stack;

public class MinStack {
    public static void main(String[] args) {
        Stack<Integer> values = new Stack<>();
        Stack<Integer> minimums = new Stack<>();
        for (int number : new int[]{5, 2, 7}) {
            values.push(number);
            // Keep the minimum so far at the top of the second stack.
            if (minimums.isEmpty()) { minimums.push(number); }
            else { minimums.push(Math.min(number, minimums.peek())); }
        }
        System.out.println("Minimum: " + minimums.peek());
        values.pop(); minimums.pop();
        System.out.println("After pop: " + minimums.peek());
    }
}
