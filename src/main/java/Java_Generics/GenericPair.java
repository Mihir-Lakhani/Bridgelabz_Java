/*
 * Problem: Keep two typed values together.
 * Run the example and print the result.
 */
package Java_Generics;


public class GenericPair {
    static class Pair<A, B> {
        A first; B second;
        Pair(A first, B second) { this.first = first; this.second = second; }
    }
    public static void main(String[] args) {
        Pair<String, Integer> student = new Pair<>("Asha", 85);
        // The two values can have different types.
        System.out.println(student.first + ": " + student.second);
    }
}
