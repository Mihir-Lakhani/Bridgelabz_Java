/*
 * Problem: Use inheritance to show a school student's details.
 * Make the objects and show the result in the console.
 */
package Java_Inheritance.AssisstedProblems;

public class SchoolManagementSystem {
    static class Person {
        String name;
        Person(String name) { this.name = name; }
        void show() { System.out.println("Name: " + name); }
    }

    static class SchoolStudent extends Person {
        SchoolStudent(String name) { super(name); }
        void showDetails() {
            // Reuse the name stored by the parent class.
            show();
            System.out.println("Type: SchoolStudent");
        }
    }

    public static void main(String[] args) {
        // A child object can use the parent constructor and method.
        SchoolStudent item = new SchoolStudent("Mihir");
        item.showDetails();
    }
}
