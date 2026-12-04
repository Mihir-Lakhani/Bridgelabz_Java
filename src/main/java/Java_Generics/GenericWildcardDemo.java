/*
 * Problem: Read numbers from a list using a wildcard.
 * Run the example and print the result.
 */
package Java_Generics;

import java.util.*;

public class GenericWildcardDemo {
    static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number number : numbers) { total += number.doubleValue(); }
        return total;
    }
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 4, 6);
        // This method also accepts a list of Double values.
        System.out.println(sum(numbers));
    }
}
