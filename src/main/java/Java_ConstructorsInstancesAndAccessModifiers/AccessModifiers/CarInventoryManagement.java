/*
 * Problem: Use private car fields and a public method to show the car price.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class CarInventoryManagement {
    static class Car {
        private String name;
        private int price;

        Car(String name, int price) {
            this.name = name;
            this.price = price;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("price: " + price);
        }
    }

    public static void main(String[] args) {
        // Make one sample car object.
        Car item = new Car("Hatchback", 600000);
        item.showDetails();
    }
}
