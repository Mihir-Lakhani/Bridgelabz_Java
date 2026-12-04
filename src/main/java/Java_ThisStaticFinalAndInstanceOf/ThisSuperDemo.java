/*
 * Problem: Use this and super in a parent and child class.
 * Make the objects and show the result in the console.
 */
package Java_ThisStaticFinalAndInstanceOf;

public class ThisSuperDemo {
    static class Person {
        String name;
        Person(String name) { this.name = name; }
    }
    static class Student extends Person {
        int marks;
        Student(String name, int marks) {
            // super calls the parent constructor.
            super(name);
            this.marks = marks;
        }
    }
    public static void main(String[] args) {
        Student student = new Student("Ravi", 80);
        // this stored marks in the current object.
        System.out.println(student.name + ": " + student.marks);
    }
}
