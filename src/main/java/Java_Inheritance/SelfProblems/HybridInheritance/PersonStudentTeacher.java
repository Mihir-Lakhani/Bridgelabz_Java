/*
 * Problem: Combine a Person parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class PersonStudentTeacher {
    interface Describable { void describe(); }
    static class Person { String group; Person(String group) { this.group = group; } }
    static class Student extends Person implements Describable {
        Student(String group) { super(group); }
        public void describe() { System.out.println(group + ": Student"); }
    }
    static class Teacher extends Person implements Describable {
        Teacher(String group) { super(group); }
        public void describe() { System.out.println(group + ": Teacher"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Student("School");
        Describable second = new Teacher("School");
        first.describe(); second.describe();
    }
}
