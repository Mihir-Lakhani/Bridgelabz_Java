/*
 * Problem: Keep contacts in a simple linked list.
 * Use a small sample input and print the answer.
 */
package Java_LinkedLists.PracticeProblems;

import java.util.LinkedList;

public class ContactBook {
    public static void main(String[] args) {
        LinkedList<String> contacts = new LinkedList<>();
        // Add contacts in the order they were received.
        contacts.add("Asha: 9999000001");
        contacts.add("Ravi: 9999000002");
        // Search the list for a contact name.
        for (String contact : contacts) {
            if (contact.startsWith("Ravi")) { System.out.println(contact); }
        }
    }
}
