/*
 * Problem: Connect a teacher with a classroom.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class ClassroomTeacher {
    static class Teacher {
        String name;
        Teacher(String name) { this.name = name; }
    }

    static class Classroom {
        Teacher member;
        Classroom(Teacher member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Classroom contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Teacher first = new Teacher("Anita");
        Classroom second = new Classroom(first);
        second.show();
    }
}
