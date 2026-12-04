/*
 * Problem: Create a restaurant order and calculate the cost of three sandwiches.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_2;

public class RestaurantOrderManagement {
    static class RestaurantOrder {
        private String name;
        private int itemPrice;

        RestaurantOrder(String name, int itemPrice) {
            this.name = name;
            this.itemPrice = itemPrice;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("item price: " + itemPrice * 3);
        }
    }

    public static void main(String[] args) {
        // Make one sample restaurantorder object.
        RestaurantOrder item = new RestaurantOrder("Sandwich", 120);
        item.showDetails();
    }
}
