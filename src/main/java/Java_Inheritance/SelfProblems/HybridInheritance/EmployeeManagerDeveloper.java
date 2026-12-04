/*
 * Problem: Combine a Employee parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class EmployeeManagerDeveloper {
    interface Describable { void describe(); }
    static class Employee { String group; Employee(String group) { this.group = group; } }
    static class Manager extends Employee implements Describable {
        Manager(String group) { super(group); }
        public void describe() { System.out.println(group + ": Manager"); }
    }
    static class Developer extends Employee implements Describable {
        Developer(String group) { super(group); }
        public void describe() { System.out.println(group + ": Developer"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new Manager("Office");
        Describable second = new Developer("Office");
        first.describe(); second.describe();
    }
}
