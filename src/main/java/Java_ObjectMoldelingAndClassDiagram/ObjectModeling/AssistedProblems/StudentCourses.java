/*
 * Problem: Connect a course with its student.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class StudentCourses {
    static class Student {
        String name;
        Student(String name) { this.name = name; }
    }

    static class Course {
        Student member;
        Course(Student member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Course contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Student first = new Student("Java");
        Course second = new Course(first);
        second.show();
    }
}
