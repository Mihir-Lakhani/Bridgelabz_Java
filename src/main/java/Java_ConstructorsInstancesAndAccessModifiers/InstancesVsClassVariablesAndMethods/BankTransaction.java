/*
 * Problem: Show an instance amount and the total number of transactions.
 * Create the object, then print its details and the object count.
 */
package Java_ConstructorsInstancesAndAccessModifiers.InstancesVsClassVariablesAndMethods;

public class BankTransaction {
    static class Transaction {
        private String name;
        private int amount;
        private static int count = 0;

        Transaction(String name, int amount) {
            this.name = name;
            this.amount = amount;
            count++;
        }

        void showDetails() {
            // Print the values stored in this object.
            System.out.println("Name: " + name);
            System.out.println("amount: " + amount);
            System.out.println("Objects created: " + count);
        }
    }

    public static void main(String[] args) {
        // Make one sample transaction object.
        Transaction item = new Transaction("Deposit", 500);
        item.showDetails();
    }
}
