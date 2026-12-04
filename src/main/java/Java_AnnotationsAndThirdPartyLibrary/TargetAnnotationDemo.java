/*
 * Problem: Restrict a custom annotation to methods.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.*;

public class TargetAnnotationDemo {
    @Target(ElementType.METHOD)
    @interface Action { }
    @Action
    static void run() { System.out.println("Running"); }
    public static void main(String[] args) {
        // @Action is allowed on methods only.
        run();
    }
}
