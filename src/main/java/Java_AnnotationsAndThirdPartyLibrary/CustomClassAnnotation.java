/*
 * Problem: Read a custom annotation placed on a class.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.*;

public class CustomClassAnnotation {
    @Retention(RetentionPolicy.RUNTIME)
    @interface Author { String name(); }
    @Author(name = "Mihir")
    static class Book { }
    public static void main(String[] args) {
        // Read the annotation from the class at runtime.
        Author author = Book.class.getAnnotation(Author.class);
        System.out.println(author.name());
    }
}
