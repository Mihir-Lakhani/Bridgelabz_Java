/*
 * Problem: Insert a node before the head of a circular linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.CircularLinkedList;

public class InsertNode {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.next = last; last.next = first;
        // Place the new node between the last and first nodes.
        Node added = new Node(40);
        last.next = added;
        added.next = first;
        last = added;
        // Print one full circle.
        Node item = first;
        do {
            System.out.println(item.value);
            item = item.next;
        } while (item != first);
    }
}
