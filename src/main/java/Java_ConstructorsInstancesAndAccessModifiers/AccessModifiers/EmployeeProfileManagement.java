/*
 * Problem: Keep employee salary private and display it through a method.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class EmployeeProfileManagement {
    static class EmployeeProfile {
        private String name;
        private int salary;

        EmployeeProfile(String name, int salary) {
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
        // Make one sample employeeprofile object.
        EmployeeProfile item = new EmployeeProfile("Aman", 25000);
        item.showDetails();
    }
}
