/*
 * Problem: Find the last node in a circular linked list.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.CircularLinkedList;

public class FindLast {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.next = last; last.next = first;
        // The last node points back to the first node.
        Node cursor = first;
        while (cursor.next != first) {
            cursor = cursor.next;
        }
        System.out.println("Last: " + cursor.value);
        // Print one full circle.
        Node item = first;
        do {
            System.out.println(item.value);
            item = item.next;
        } while (item != first);
    }
}
