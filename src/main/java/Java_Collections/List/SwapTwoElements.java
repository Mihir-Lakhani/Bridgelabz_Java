/*
 * Problem: Swap two elements in a list.
 * Run the example and print the result.
 */
package Java_Collections.List;

import java.util.*;

public class SwapTwoElements {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Asha", "Ravi", "Mihir"));
        // Collections.swap exchanges the values at two indexes.
        Collections.swap(names, 0, 2);
        System.out.println(names);
    }
}
