/*
 * Problem: Use single inheritance with Account and SavingsAccount.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.SingleInheritance;

public class AccountAndSavings {
    static class Account { String name; Account(String name) { this.name = name; } }
    static class SavingsAccount extends Account {
        SavingsAccount(String name) { super(name); }
        void show() { System.out.println(name + ": SavingsAccount"); }
    }
    public static void main(String[] args) {
        // The child object uses the field from its parent.
        SavingsAccount item = new SavingsAccount("ACC101");
        item.show();
    }
}
