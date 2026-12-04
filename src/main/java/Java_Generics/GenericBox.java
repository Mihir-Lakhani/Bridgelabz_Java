/*
 * Problem: Store and read a value from a generic box.
 * Run the example and print the result.
 */
package Java_Generics;


public class GenericBox {
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
    }
    public static void main(String[] args) {
        // A generic box can hold different types safely.
        Box<String> box = new Box<>("Hello");
        System.out.println(box.get());
    }
}
