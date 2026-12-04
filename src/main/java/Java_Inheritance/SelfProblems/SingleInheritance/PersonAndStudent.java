/*
 * Problem: Use single inheritance with Person and Student.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class PersonAndStudent {
    static class Person { String name; Person(String name) { this.name = name; } }
    static class Student extends Person {
        Student(String name) { super(name); }
        void show() { System.out.println(name + ": Student"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Student item = new Student("Riya");
        item.show();
    }
}
