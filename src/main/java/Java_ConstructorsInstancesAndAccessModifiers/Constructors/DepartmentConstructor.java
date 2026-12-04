/*
 * Problem: Use a constructor to set a department's details.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.Constructors;

public class DepartmentConstructor {
    static class Department {
        private String name;
        private int employeeCount;

        Department(String name, int employeeCount) {
            this.name = name;
            this.employeeCount = employeeCount;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("employee count: " + employeeCount);
        }
    }

    public static void main(String[] args) {
        // Make one sample department object.
        Department item = new Department("Accounts", 6);
        item.showDetails();
    }
}
