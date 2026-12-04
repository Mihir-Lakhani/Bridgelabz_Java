/*
 * Problem: Show how @Override checks a child method.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;


public class BuiltInAnnotationsDemo {
    static class Animal { void sound() { System.out.println("Animal"); } }
    static class Dog extends Animal {
        // The annotation asks Java to check the method name.
        @Override
        void sound() { System.out.println("Bark"); }
    }
    public static void main(String[] args) { new Dog().sound(); }
}
