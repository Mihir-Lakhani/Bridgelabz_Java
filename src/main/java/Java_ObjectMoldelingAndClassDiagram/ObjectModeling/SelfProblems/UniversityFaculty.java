/*
 * Problem: Model a faculty and one of its professors.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems;

public class UniversityFaculty {
    static class Professor {
        String name;
        Professor(String name) { this.name = name; }
    }

    static class Faculty {
        Professor member;
        Faculty(Professor member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Faculty contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Professor first = new Professor("Dr Shah");
        Faculty second = new Faculty(first);
        second.show();
    }
}
