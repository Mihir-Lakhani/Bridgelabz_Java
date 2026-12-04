/*
 * Problem: Show car details and count how many car objects were created.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class CarInventory {
    static class Car {
        private String name;
        private int price;
        private static int count = 0;

        Car(String name, int price) {
            this.name = name;
            this.price = price;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("price: " + price);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample car object.
        Car item = new Car("SUV", 800000);
        item.showDetails();
    }
}
