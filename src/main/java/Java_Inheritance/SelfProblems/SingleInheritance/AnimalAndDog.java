/*
 * Problem: Use single inheritance with Animal and Dog.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class AnimalAndDog {
    static class Animal { String name; Animal(String name) { this.name = name; } }
    static class Dog extends Animal {
        Dog(String name) { super(name); }
        void show() { System.out.println(name + ": Dog"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Dog item = new Dog("Bruno");
        item.show();
    }
}
