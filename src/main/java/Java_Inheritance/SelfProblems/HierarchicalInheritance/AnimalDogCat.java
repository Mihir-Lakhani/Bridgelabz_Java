/*
 * Problem: Use one Animal parent for Dog and Cat.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class AnimalDogCat {
    static class Animal { String group; Animal(String group) { this.group = group; } }
    static class Dog extends Animal {
        Dog(String group) { super(group); }
        void show() { System.out.println(group + ": Dog"); }
    }
    static class Cat extends Animal {
        Cat(String group) { super(group); }
        void show() { System.out.println(group + ": Cat"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Dog("Pet").show();
        new Cat("Pet").show();
    }
}
