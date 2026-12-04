/*
 * Problem: Find the next larger value to the right of each number.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.StacksAndQueue;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] values = {4, 5, 2, 10};
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        Stack<Integer> waiting = new Stack<>();
        for (int i = 0; i < values.length; i++) {
            // Resolve earlier values when a larger one appears.
            while (!waiting.isEmpty() && values[i] > values[waiting.peek()]) {
                result[waiting.pop()] = values[i];
            }
            waiting.push(i);
        }
        System.out.println(Arrays.toString(result));
    }
}
