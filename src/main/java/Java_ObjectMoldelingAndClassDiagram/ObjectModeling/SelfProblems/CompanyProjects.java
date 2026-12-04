/*
 * Problem: Model a company and one of its projects.
 * Make the objects and show the result in the console.
 */
package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.SelfProblems;

public class CompanyProjects {
    static class Project {
        String name;
        Project(String name) { this.name = name; }
    }

    static class Company {
        Project member;
        Company(Project member) { this.member = member; }
        void show() {
            // Read the linked object's name.
            System.out.println("Company contains: " + member.name);
        }
    }

    public static void main(String[] args) {
        // Keep the two related objects together.
        Project first = new Project("Website");
        Company second = new Company(first);
        second.show();
    }
}
