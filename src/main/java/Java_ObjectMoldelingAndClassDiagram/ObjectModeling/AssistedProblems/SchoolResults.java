/*
 * Problem: Connect a student with a result record.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class SchoolResults {
    static class Student {
        String name;
        Student(String name) { this.name = name; }
    }

    static class Result {
        Student member;
        Result(Student member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Result contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Student first = new Student("Riya");
        Result second = new Result(first);
        second.show();
    }
}
