/*
 * Problem: Replace a name at a given linked-list position.
 * Use a small list of names and print the result.
 */
package Java_LinkedLists.SampleProblems;

import java.util.LinkedList;

public class UpdateValueExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        // Add or change the sample names.
        names.add("Asha");
        names.add("Ravi");
        names.set(1, "Mihir");
        // Show the list after the operation.
        System.out.println(names);
    }
}
