/*
 * Problem: Use a constructor to set a library member's details.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.Constructors;

public class LibraryMemberConstructor {
    static class LibraryMember {
        private String name;
        private int borrowedBooks;

        LibraryMember(String name, int borrowedBooks) {
            this.name = name;
            this.borrowedBooks = borrowedBooks;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("borrowed books: " + borrowedBooks);
        }
    }

    public static void main(String[] args) {
        // Make one sample librarymember object.
        LibraryMember item = new LibraryMember("Neha", 2);
        item.showDetails();
    }
}
