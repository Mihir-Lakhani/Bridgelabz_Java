/*
 * Problem: Use multilevel inheritance with Animal, Mammal, and Dog.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class AnimalMammalDog {
    static class Animal { String name; Animal(String name) { this.name = name; } }
    static class Mammal extends Animal {
        Mammal(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class Dog extends Mammal {
        Dog(String name) { super(name); }
        void show() { showName(); System.out.println("Type: Dog"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        Dog item = new Dog("Bruno");
        item.show();
    }
}
