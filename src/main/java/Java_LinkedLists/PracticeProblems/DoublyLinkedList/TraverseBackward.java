/*
 * Problem: Print a doubly linked list from last to first.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.DoublyLinkedList;

public class TraverseBackward {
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
        // Follow previous links from the last node.
        // Print from the last node toward the first.
        Node item = last;
        while (item != null) {
            System.out.println(item.value);
            item = item.prev;
        }
    }
}
