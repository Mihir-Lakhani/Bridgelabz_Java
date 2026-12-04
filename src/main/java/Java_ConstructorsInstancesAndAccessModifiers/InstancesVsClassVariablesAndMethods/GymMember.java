/*
 * Problem: Show member details and count the membership objects.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class GymMember {
    static class Member {
        private String name;
        private int monthlyFee;
        private static int count = 0;

        Member(String name, int monthlyFee) {
            this.name = name;
            this.monthlyFee = monthlyFee;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("monthly fee: " + monthlyFee);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample member object.
        Member item = new Member("Priya", 1000);
        item.showDetails();
    }
}
