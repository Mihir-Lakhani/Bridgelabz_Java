/*
 * Problem: Mark an old method with @Deprecated.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;


public class DeprecatedMethodDemo {
    @Deprecated
    static void oldGreeting() { System.out.println("Hello"); }
    static void newGreeting() { System.out.println("Hi"); }
    public static void main(String[] args) {
        // New code should call the replacement method.
        newGreeting();
    }
}
