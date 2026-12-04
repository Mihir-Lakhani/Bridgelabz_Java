/*
 * Problem: Show member details and count the member objects.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class LibraryMember {
    static class Member {
        private String name;
        private int borrowedBooks;
        private static int count = 0;

        Member(String name, int borrowedBooks) {
            this.name = name;
            this.borrowedBooks = borrowedBooks;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("borrowed books: " + borrowedBooks);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample member object.
        Member item = new Member("Sara", 3);
        item.showDetails();
    }
}
