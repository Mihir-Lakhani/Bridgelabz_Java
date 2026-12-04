/*
 * Problem: Print each circular linked-list node exactly once.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.CircularLinkedList;

public class TraverseOnce {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10), second = new Node(20), last = new Node(30);
        first.next = second; second.next = last; last.next = first;
        // Stop when the next visit would be the first node again.
        // Print one full circle.
        Node item = first;
        do {
            System.out.println(item.value);
            item = item.next;
        } while (item != first);
    }
}
