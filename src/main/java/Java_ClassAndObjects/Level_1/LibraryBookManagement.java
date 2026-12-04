/*
 * Problem: Create a library book object and show its price.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_1;

public class LibraryBookManagement {
    static class LibraryBook {
        private String name;
        private int price;

        LibraryBook(String name, int price) {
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
        // Make one sample librarybook object.
        LibraryBook item = new LibraryBook("Java Basics", 450);
        item.showDetails();
    }
}
