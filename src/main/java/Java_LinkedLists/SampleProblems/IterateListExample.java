/*
 * Problem: Visit every item in a linked list.
 * Use a small list of names and print the result.
 */
package Java_LinkedLists.SampleProblems;

import java.util.LinkedList;

public class IterateListExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        // Add or change the sample names.
        names.add("Asha");
        names.add("Ravi");
        for (String name : names) { System.out.println(name); }
        // Show the list after the operation.
        System.out.println(names);
    }
}
