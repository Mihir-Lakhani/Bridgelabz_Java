/*
 * Problem: Insert a node at the start of a doubly linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.DoublyLinkedList;

public class InsertAtHead {
    static class Node {
        int value;
        Node next;
        Node prev;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.prev = first;
        second.next = last; last.prev = second;
        // Connect the new node before the old first node.
        Node added = new Node(5);
        added.next = first;
        first.prev = added;
        first = added;
        // Print from the first node toward the last.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
