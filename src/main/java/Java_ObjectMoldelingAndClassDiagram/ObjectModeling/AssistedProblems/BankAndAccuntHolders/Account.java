/*
Problem: Build the bank and accunt holders example; implement its account class.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems.BankAndAccuntHolders;

class Account {
    private String accountNumber;
    private double balance;
    private Bank bank;
    private Customer customer;

    Account(String accountNumber, double balance, Bank bank, Customer customer){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.bank = bank;
        this.customer = customer;
    }

    // Return account number.
    public String getAccountNumber() {
        return accountNumber;
    }

    // Return balance.
    public double getBalance() {
        return balance;
    }

    // Return bank.
    public Bank getBank() {
        return bank;
    }

    // Return customer.
    public Customer getCustomer() {
        return customer;
    }
}
