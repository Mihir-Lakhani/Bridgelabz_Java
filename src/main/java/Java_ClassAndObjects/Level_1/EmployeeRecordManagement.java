/*
 * Problem: Create an employee object and calculate annual salary.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_1;

public class EmployeeRecordManagement {
    static class Employee {
        private String name;
        private int monthlySalary;

        Employee(String name, int monthlySalary) {
            this.name = name;
            this.monthlySalary = monthlySalary;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("monthly salary: " + monthlySalary * 12);
        }
    }

    public static void main(String[] args) {
        // Make one sample employee object.
        Employee item = new Employee("Asha", 30000);
        item.showDetails();
    }
}
