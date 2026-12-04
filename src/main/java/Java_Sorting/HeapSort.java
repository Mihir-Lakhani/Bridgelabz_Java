/*
 * Problem: Sort numbers by repeatedly moving the largest heap value to the end.
 * Run the example and print the result.
 */
package Java_Sorting;

import java.util.Arrays;

public class HeapSort {
    static void heapify(int[] values, int size, int root) {
        int largest = root, left = root * 2 + 1, right = root * 2 + 2;
        if (left < size && values[left] > values[largest]) { largest = left; }
        if (right < size && values[right] > values[largest]) { largest = right; }
        if (largest != root) {
            int temp = values[root]; values[root] = values[largest]; values[largest] = temp;
            heapify(values, size, largest);
        }
    }
    public static void main(String[] args) {
        int[] values = {7, 2, 9, 1, 5};
        // Build a max heap.
        for (int i = values.length / 2 - 1; i >= 0; i--) { heapify(values, values.length, i); }
        for (int end = values.length - 1; end > 0; end--) {
            // Put the largest value in its final place.
            int temp = values[0]; values[0] = values[end]; values[end] = temp;
            heapify(values, end, 0);
        }
        System.out.println(Arrays.toString(values));
    }
}
