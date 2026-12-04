/*
 * Problem: Print values of different types through one generic method.
 * Run the example and print the result.
 */
package Java_Generics;


public class GenericMethodDemo {
    static <T> void printValue(T value) { System.out.println(value); }
    public static void main(String[] args) {
        // One method works for both text and numbers.
        printValue("Java");
        printValue(21);
    }
}
