/*
 * Problem: Combine a Account parent class and an interface for two child types.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.HybridInheritance;

public class AccountSavingsCurrent {
    interface Describable { void describe(); }
    static class Account { String group; Account(String group) { this.group = group; } }
    static class SavingsAccount extends Account implements Describable {
        SavingsAccount(String group) { super(group); }
        public void describe() { System.out.println(group + ": SavingsAccount"); }
    }
    static class CurrentAccount extends Account implements Describable {
        CurrentAccount(String group) { super(group); }
        public void describe() { System.out.println(group + ": CurrentAccount"); }
    }
    public static void main(String[] args) {
        // Each child inherits a field and follows the interface.
        Describable first = new SavingsAccount("Bank");
        Describable second = new CurrentAccount("Bank");
        first.describe(); second.describe();
    }
}
