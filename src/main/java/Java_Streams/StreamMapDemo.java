/*
 * Problem: Convert names to uppercase with a stream.
 * Run the example and print the result.
 */
package Java_Streams;

import java.util.*;

public class StreamMapDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asha", "Ravi");
        // map changes each name before printing it.
        names.stream().map(name -> name.toUpperCase()).forEach(name -> System.out.println(name));
    }
}
