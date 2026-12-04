/*
 * Problem: Print a doubly linked list from first to last.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.DoublyLinkedList;

public class TraverseForward {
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
        // Follow next links from the first node.
        // Print from the first node toward the last.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
