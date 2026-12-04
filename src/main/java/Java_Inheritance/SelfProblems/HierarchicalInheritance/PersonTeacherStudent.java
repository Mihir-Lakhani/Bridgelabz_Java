/*
 * Problem: Use one Person parent for Teacher and Student.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class PersonTeacherStudent {
    static class Person { String group; Person(String group) { this.group = group; } }
    static class Teacher extends Person {
        Teacher(String group) { super(group); }
        void show() { System.out.println(group + ": Teacher"); }
    }
    static class Student extends Person {
        Student(String group) { super(group); }
        void show() { System.out.println(group + ": Student"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Teacher("School").show();
        new Student("School").show();
    }
}
