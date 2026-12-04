/*
 * Problem: Compare indexed access in an array and a linked list.
 * Print the result for a small example.
 */
package Java_Complexity;

import java.util.LinkedList;

public class ArrayVsLinkedListAccess {
    public static void main(String[] args) {
        int[] array = {4, 8, 12, 16};
        LinkedList<Integer> list = new LinkedList<>();
        for (int value : array) { list.add(value); }
        // An array reaches an index directly.
        System.out.println("Array item: " + array[2]);
        // A linked list walks through nodes for indexed access.
        System.out.println("List item: " + list.get(2));
    }
}
