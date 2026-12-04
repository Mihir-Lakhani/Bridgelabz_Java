/*
 * Problem: Keep an insurance premium private and display it through a method.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class VehicleInsuranceDetails {
    static class Vehicle {
        private String name;
        private int premium;

        Vehicle(String name, int premium) {
            this.name = name;
            this.premium = premium;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("premium: " + premium);
        }
    }

    public static void main(String[] args) {
        // Make one sample vehicle object.
        Vehicle item = new Vehicle("Bike", 700);
        item.showDetails();
    }
}
