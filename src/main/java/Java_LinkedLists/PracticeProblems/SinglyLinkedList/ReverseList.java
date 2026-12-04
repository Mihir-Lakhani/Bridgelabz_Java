/*
 * Problem: Reverse a singly linked list by changing its links.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.SinglyLinkedList;

public class ReverseList {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        // Reverse one link at a time.
        Node previous = null;
        Node cursor = first;
        while (cursor != null) {
            Node next = cursor.next;
            cursor.next = previous;
            previous = cursor;
            cursor = next;
        }
        first = previous;
        // Print the finished list.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
