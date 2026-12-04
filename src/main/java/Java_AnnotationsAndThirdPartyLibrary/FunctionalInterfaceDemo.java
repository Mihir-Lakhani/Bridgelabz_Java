/*
 * Problem: Use @FunctionalInterface with one abstract method.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;


public class FunctionalInterfaceDemo {
    @FunctionalInterface
    interface Greeting { void sayHello(String name); }
    public static void main(String[] args) {
        // A lambda supplies the one method.
        Greeting greeting = name -> System.out.println("Hello " + name);
        greeting.sayHello("Ravi");
    }
}
