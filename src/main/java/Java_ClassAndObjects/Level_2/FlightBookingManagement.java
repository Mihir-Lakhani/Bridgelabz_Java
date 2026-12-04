/*
 * Problem: Create a flight booking and calculate the cost of two tickets.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_2;

public class FlightBookingManagement {
    static class FlightBooking {
        private String name;
        private int ticketPrice;

        FlightBooking(String name, int ticketPrice) {
            this.name = name;
            this.ticketPrice = ticketPrice;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("ticket price: " + ticketPrice * 2);
        }
    }

    public static void main(String[] args) {
        // Make one sample flightbooking object.
        FlightBooking item = new FlightBooking("Delhi", 5000);
        item.showDetails();
    }
}
