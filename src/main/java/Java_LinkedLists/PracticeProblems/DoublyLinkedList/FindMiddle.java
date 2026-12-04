/*
 * Problem: Find the middle node in a doubly linked list.
 * Use three starting nodes and print the result.
 * Input: Sample values created in the main method.
 * Work: Go through the values one step at a time.
 * Result: The answer is printed in the console.
 */
package Java_LinkedLists.PracticeProblems.DoublyLinkedList;

public class FindMiddle {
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
        // Move one pointer once and another pointer twice.
        Node slow = first;
        Node fast = first;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("Middle: " + slow.value);
        // Print from the first node toward the last.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
