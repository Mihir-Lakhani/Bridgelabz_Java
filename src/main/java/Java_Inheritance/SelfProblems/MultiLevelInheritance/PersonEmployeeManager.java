/*
 * Problem: Use multilevel inheritance with Person, Employee, and Manager.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class PersonEmployeeManager {
    static class Person { String name; Person(String name) { this.name = name; } }
    static class Employee extends Person {
        Employee(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class Manager extends Employee {
        Manager(String name) { super(name); }
        void show() { showName(); System.out.println("Type: Manager"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        Manager item = new Manager("Asha");
        item.show();
    }
}
