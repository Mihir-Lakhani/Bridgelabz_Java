/*
 * Problem: Calculate salary through an abstract employee class.
 * Make the objects and show the result in the console.
 */
package Java_EncapsulationPolymorphismInterfaceandAbstractClass;

public class EmployeeManagementWithAbstraction {
    static abstract class Employee {
        private String name;
        Employee(String name) { this.name = name; }
        String getName() { return name; }
        abstract int salary();
    }
    static class FullTimeEmployee extends Employee {
        FullTimeEmployee(String name) { super(name); }
        int salary() { return 30000; }
    }
    public static void main(String[] args) {
        // The child class supplies the salary calculation.
        Employee employee = new FullTimeEmployee("Aman");
        // Read the private name through its method.
        System.out.println(employee.getName() + ": " + employee.salary());
    }
}
