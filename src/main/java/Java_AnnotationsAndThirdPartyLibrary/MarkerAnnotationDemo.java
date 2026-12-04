/*
 * Problem: Check whether a class has a marker annotation.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.*;

public class MarkerAnnotationDemo {
    @Retention(RetentionPolicy.RUNTIME)
    @interface Important { }
    @Important
    static class Task { }
    public static void main(String[] args) {
        // A marker has no values; its presence is enough.
        System.out.println(Task.class.isAnnotationPresent(Important.class));
    }
}
