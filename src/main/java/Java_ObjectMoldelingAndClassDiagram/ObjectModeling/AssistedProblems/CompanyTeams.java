/*
 * Problem: Connect an employee with a team.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems;

public class CompanyTeams {
    static class Employee {
        String name;
        Employee(String name) { this.name = name; }
    }

    static class Team {
        Employee member;
        Team(Employee member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Team contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Employee first = new Employee("Asha");
        Team second = new Team(first);
        second.show();
    }
}
