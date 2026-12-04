/*
 * Problem: Use single inheritance with Employee and Manager.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class EmployeeAndManager {
    static class Employee { String name; Employee(String name) { this.name = name; } }
    static class Manager extends Employee {
        Manager(String name) { super(name); }
        void show() { System.out.println(name + ": Manager"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        Manager item = new Manager("Asha");
        item.show();
    }
}
