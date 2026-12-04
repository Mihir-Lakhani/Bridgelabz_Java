/*
 * Problem: Show room details and count the room objects.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class HotelRoom {
    static class Room {
        private String name;
        private int rate;
        private static int count = 0;

        Room(String name, int rate) {
            this.name = name;
            this.rate = rate;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("rate: " + rate);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample room object.
        Room item = new Room("Deluxe", 2500);
        item.showDetails();
    }
}
