/*
 * Problem: Use one Media parent for Book and Movie.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class MediaBookMovie {
    static class Media { String group; Media(String group) { this.group = group; } }
    static class Book extends Media {
        Book(String group) { super(group); }
        void show() { System.out.println(group + ": Book"); }
    }
    static class Movie extends Media {
        Movie(String group) { super(group); }
        void show() { System.out.println(group + ": Movie"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Book("Library").show();
        new Movie("Library").show();
    }
}
