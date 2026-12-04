/*
 * Problem: Create a gym membership and calculate the fee for three months.
 * Create the object, then print its details.
 */
package Java_ClassAndObjects.Level_2;

public class GymMembershipManagement {
    static class GymMembership {
        private String name;
        private int monthlyFee;

        GymMembership(String name, int monthlyFee) {
            this.name = name;
            this.monthlyFee = monthlyFee;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("monthly fee: " + monthlyFee * 3);
        }
    }

    public static void main(String[] args) {
        // Make one sample gymmembership object.
        GymMembership item = new GymMembership("Mihir", 1200);
        item.showDetails();
    }
}
