/*
Problem: Use a stream to demonstrate remove duplicates and sort numbers.
*/

package Java_Streams;

import java.util.*;
import java.util.stream.Collectors;


public class RemoveDuplicatesAndSortNumbers {
    // Run the example and print its result.
    public static void main(String[] args) {

        List<Integer> list = new ArrayList <> (List.of(5, 2, 8, 2, 1, 5, 3));

        List<Integer> newList = list.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toCollection(ArrayList::new));

        System.out.println(newList);

    }
}