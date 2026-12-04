/*
 * Problem: Search for a value in a circular linked list.
 * Use three starting nodes and print the result.
 * Input: Sample values created in the main method.
 * Work: Go through the values one step at a time.
 * Result: The answer is printed in the console.
 */
package Java_LinkedLists.PracticeProblems.CircularLinkedList;

public class SearchValue {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.next = last; last.next = first;
        // Visit at most one full circle.
        boolean found = false;
        Node cursor = first;
        do {
            if (cursor.value == 20) {
                found = true;
                break;
            }
            cursor = cursor.next;
        } while (cursor != first);
        System.out.println("Found: " + found);
        // Print one full circle.
        Node item = first;
        do {
            System.out.println(item.value);
            item = item.next;
        } while (item != first);
    }
}
