/*
 * Problem: Use one Employee parent for Developer and Designer.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class EmployeeDeveloperDesigner {
    static class Employee { String group; Employee(String group) { this.group = group; } }
    static class Developer extends Employee {
        Developer(String group) { super(group); }
        void show() { System.out.println(group + ": Developer"); }
    }
    static class Designer extends Employee {
        Designer(String group) { super(group); }
        void show() { System.out.println(group + ": Designer"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new Developer("Company").show();
        new Designer("Company").show();
    }
}
