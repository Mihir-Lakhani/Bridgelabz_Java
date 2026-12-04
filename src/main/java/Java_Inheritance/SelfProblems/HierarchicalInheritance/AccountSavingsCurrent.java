/*
 * Problem: Use one Account parent for SavingsAccount and CurrentAccount.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HierarchicalInheritance;

public class AccountSavingsCurrent {
    static class Account { String group; Account(String group) { this.group = group; } }
    static class SavingsAccount extends Account {
        SavingsAccount(String group) { super(group); }
        void show() { System.out.println(group + ": SavingsAccount"); }
    }
    static class CurrentAccount extends Account {
        CurrentAccount(String group) { super(group); }
        void show() { System.out.println(group + ": CurrentAccount"); }
    }
    public static void main(String[] args) {
        // The two child objects share a parent type.
        new SavingsAccount("Bank").show();
        new CurrentAccount("Bank").show();
    }
}
