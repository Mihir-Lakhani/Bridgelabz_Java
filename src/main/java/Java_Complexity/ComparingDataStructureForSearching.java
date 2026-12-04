/*
 * Problem: Search the same value in a list and a set.
 * Print the result for a small example.
 */
package Java_Complexity;

import java.util.ArrayList;
import java.util.HashSet;

public class ComparingDataStructureForSearching {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        HashSet<String> set = new HashSet<>();
        for (String name : new String[]{"Asha", "Ravi", "Mihir"}) {
            list.add(name); set.add(name);
        }
        // Both collections can tell whether a name is present.
        System.out.println("List: " + list.contains("Ravi"));
        System.out.println("Set: " + set.contains("Ravi"));
        // A hash set is suited to repeated membership checks.
    }
}
