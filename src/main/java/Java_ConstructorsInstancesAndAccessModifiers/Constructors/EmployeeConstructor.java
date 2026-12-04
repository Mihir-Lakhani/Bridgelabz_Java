/*
 * Problem: Use a constructor to set an employee's name and salary.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.Constructors;

public class EmployeeConstructor {
    static class Employee {
        private String name;
        private int salary;

        Employee(String name, int salary) {
            this.name = name;
            this.salary = salary;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("salary: " + salary);
        }
    }

    public static void main(String[] args) {
        // Make one sample employee object.
        Employee item = new Employee("Kavya", 28000);
        item.showDetails();
    }
}
