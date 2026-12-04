/*
 * Problem: Print linked-list items in reverse order.
 * Use a small list of names and print the result.
 */
package Java_LinkedLists.SampleProblems;

import java.util.LinkedList;

public class ReverseListExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        // Add or change the sample names.
        names.add("Asha");
        names.add("Ravi");
        for (int i = names.size() - 1; i >= 0; i--) { System.out.println(names.get(i)); }
        // Show the list after the operation.
        System.out.println(names);
    }
}
