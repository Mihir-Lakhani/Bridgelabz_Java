/*
 * Problem: Insert a name at the front of a linked list.
 * Use a small list of names and print the result.
 */
package Java_LinkedLists.SampleProblems;

import java.util.LinkedList;

public class AddFirstExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        // Add or change the sample names.
        names.add("Ravi");
        names.addFirst("Asha");
        // Show the list after the operation.
        System.out.println(names);
    }
}
