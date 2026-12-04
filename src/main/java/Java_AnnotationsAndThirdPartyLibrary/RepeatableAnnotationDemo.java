/*
 * Problem: Put the same annotation on a class twice.
 * Run this small example to see the result.
 */
package Java_AnnotationsAndThirdPartyLibrary;

import java.lang.annotation.*;

public class RepeatableAnnotationDemo {
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Tags.class)
    @interface Tag { String value(); }
    @Retention(RetentionPolicy.RUNTIME)
    @interface Tags { Tag[] value(); }
    @Tag("Java") @Tag("Practice")
    static class Lesson { }
    public static void main(String[] args) {
        // getAnnotationsByType returns both labels.
        for (Tag tag : Lesson.class.getAnnotationsByType(Tag.class)) {
            System.out.println(tag.value());
        }
    }
}
