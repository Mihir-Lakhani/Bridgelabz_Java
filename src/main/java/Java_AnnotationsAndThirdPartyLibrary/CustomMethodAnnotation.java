/*
 * Problem: Read a custom annotation placed on a method.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.*;

public class CustomMethodAnnotation {
    @Retention(RetentionPolicy.RUNTIME)
    @interface Note { String text(); }
    @Note(text = "Print a greeting")
    static void greet() { System.out.println("Hello"); }
    public static void main(String[] args) throws Exception {
        // Find the method and its annotation.
        Note note = CustomMethodAnnotation.class.getDeclaredMethod("greet").getAnnotation(Note.class);
        System.out.println(note.text());
        greet();
    }
}
