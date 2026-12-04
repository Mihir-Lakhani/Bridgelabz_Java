/*
 * Problem: Model a student and the student's report card.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems;

public class SchoolReportCard {
    static class Student {
        String name;
        Student(String name) { this.name = name; }
    }

    static class ReportCard {
        Student member;
        ReportCard(Student member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("ReportCard contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Student first = new Student("Rahul");
        ReportCard second = new ReportCard(first);
        second.show();
    }
}
