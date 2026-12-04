/*
 * Problem: Keep a savings account balance private and show it safely.
 * Create the object, then print its details.
 */
package Java_ConstructorsInstancesAndAccessModifiers.AccessModifiers;

public class SavingsAccountManagement {
    static class SavingsAccount {
        private String name;
        private int balance;

        SavingsAccount(String name, int balance) {
            this.name = name;
            this.balance = balance;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("balance: " + balance);
        }
    }

    public static void main(String[] args) {
        // Make one sample savingsaccount object.
        SavingsAccount item = new SavingsAccount("Mihir", 1000);
        item.showDetails();
    }
}
