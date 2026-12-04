/*
 * Problem: Use multilevel inheritance with Building, School, and Classroom.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class BuildingSchoolClassroom {
    static class Building { String name; Building(String name) { this.name = name; } }
    static class School extends Building {
        School(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class Classroom extends School {
        Classroom(String name) { super(name); }
        void show() { showName(); System.out.println("Type: Classroom"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        Classroom item = new Classroom("Room 10");
        item.show();
    }
}
