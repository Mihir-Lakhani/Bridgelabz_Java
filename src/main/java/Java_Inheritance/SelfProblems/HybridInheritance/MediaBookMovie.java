/*
 * Problem: Combine a Media parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class MediaBookMovie {
    interface Describable { void describe(); }
    static class Media { String group; Media(String group) { this.group = group; } }
    static class Book extends Media implements Describable {
        Book(String group) { super(group); }
        public void describe() { System.out.println(group + ": Book"); }
    }
    static class Movie extends Media implements Describable {
        Movie(String group) { super(group); }
        public void describe() { System.out.println(group + ": Movie"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Book("Entertainment");
        Describable second = new Movie("Entertainment");
        first.describe(); second.describe();
    }
}
