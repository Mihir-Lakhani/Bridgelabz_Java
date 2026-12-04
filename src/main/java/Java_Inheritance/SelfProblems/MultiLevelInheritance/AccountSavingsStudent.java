/*
 * Problem: Use multilevel inheritance with Account, SavingsAccount, and StudentAccount.
 * Create objects and print their details.
 */
package Java_Inheritance.SelfProblems.MultiLevelInheritance;

public class AccountSavingsStudent {
    static class Account { String name; Account(String name) { this.name = name; } }
    static class SavingsAccount extends Account {
        SavingsAccount(String name) { super(name); }
        void showName() { System.out.println("Name: " + name); }
    }
    static class StudentAccount extends SavingsAccount {
        StudentAccount(String name) { super(name); }
        void show() { showName(); System.out.println("Type: StudentAccount"); }
    }
    public static void main(String[] args) {
        // The last child can use methods from both classes above it.
        StudentAccount item = new StudentAccount("ACC202");
        item.show();
    }
}
