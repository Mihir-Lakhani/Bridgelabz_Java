/*
 * Problem: Use single inheritance with Product and Book.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class ProductAndBook {
    static class Product { String name; Product(String name) { this.name = name; } }
    static class Book extends Product {
        Book(String name) { super(name); }
        void show() { System.out.println(name + ": Book"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Book item = new Book("Java Basics");
        item.show();
    }
}
