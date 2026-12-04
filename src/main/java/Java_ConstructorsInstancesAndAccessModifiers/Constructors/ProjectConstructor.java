/*
 * Problem: Use a constructor to set a project's name and duration.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.Constructors;

public class ProjectConstructor {
    static class Project {
        private String name;
        private int days;

        Project(String name, int days) {
            this.name = name;
            this.days = days;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("days: " + days);
        }
    }

    public static void main(String[] args) {
        // Make one sample project object.
        Project item = new Project("Website", 15);
        item.showDetails();
    }
}
