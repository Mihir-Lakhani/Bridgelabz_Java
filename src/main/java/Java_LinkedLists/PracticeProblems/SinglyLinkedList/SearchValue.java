/*
 * Problem: Search for a value in a singly linked list.
 * Use three starting nodes and print the result.
 * Input: Sample values created in the main method.
 * Work: Go through the values one step at a time.
 * Result: The answer is printed in the console.
 */
package Java_LinkedLists.PracticeProblems.SinglyLinkedList;

public class SearchValue {
    static class Node {
        int value;
        Node next;
        Node(int value) { this.value = value; }
    }
    public static void main(String[] args) {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        // Stop when the value is found.
        boolean found = false;
        Node cursor = first;
        while (cursor != null) {
            if (cursor.value == 20) {
                found = true;
                break;
            }
            cursor = cursor.next;
        }
        System.out.println("Found: " + found);
        // Print the finished list.
        Node item = first;
        while (item != null) {
            System.out.println(item.value);
            item = item.next;
        }
    }
}
