/*
 * Problem: Insert a new node at the start of a singly linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.SinglyLinkedList;

public class InsertAtHead {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        // Link the new node before the current first node.
        Node added = new Node(5);
        added.next = first;
        first = added;
        // Print the finished list.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
