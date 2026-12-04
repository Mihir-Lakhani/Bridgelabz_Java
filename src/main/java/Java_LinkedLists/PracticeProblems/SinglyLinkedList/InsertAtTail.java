/*
 * Problem: Insert a new node at the end of a singly linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.SinglyLinkedList;

public class InsertAtTail {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        // Walk to the last node before adding a new one.
        Node cursor = first;
        while (cursor.next != null) {
            cursor = cursor.next;
        }
        cursor.next = new Node(40);
        // Print the finished list.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
