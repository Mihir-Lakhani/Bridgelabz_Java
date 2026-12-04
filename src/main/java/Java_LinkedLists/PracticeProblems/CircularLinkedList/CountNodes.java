/*
 * Problem: Count the nodes in a circular linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.CircularLinkedList;

public class CountNodes {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.next = last; last.next = first;
        // Stop after returning to the first node.
        int count = 0;
        Node cursor = first;
        do {
            count++;
            cursor = cursor.next;
        } while (cursor != first);
        System.out.println("Count: " + count);
        // Print one full circle.
        Node item = first;
        do {
            System.out.println(item.value);
            item = item.next;
        } while (item != first);
    }
}
