/*
 * Problem: Change the value stored in a singly linked list node.
 * Use three starting nodes and print the result.
 */
package Java_LinkedLists.PracticeProblems.SinglyLinkedList;

public class UpdateValue {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        // Change the value in the second node.
        first.next.value = 25;
        // Print the finished list.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
