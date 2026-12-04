/*
 * Problem: Use private rental car fields to calculate a two day charge.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class CarRentalManagement {
    static class RentalCar {
        private String name;
        private int dailyRate;

        RentalCar(String name, int dailyRate) {
            this.name = name;
            this.dailyRate = dailyRate;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("daily rate: " + dailyRate * 2);
        }
    }

    public static void main(String[] args) {
        // Make one sample rentalcar object.
        RentalCar item = new RentalCar("Sedan", 1800);
        item.showDetails();
    }
}
