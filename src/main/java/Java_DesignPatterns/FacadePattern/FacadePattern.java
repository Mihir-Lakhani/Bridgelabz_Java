/*
 * Problem: Make one simple method for a bank transfer.
 * The facade calls the account, balance, and transfer services in order.
 * Input: Sample values created in the main method.
 * Work: Create objects and call their methods.
 * Result: The answer is printed in the console.
 */
package Java_DesignPatterns.FacadePattern;

class AccountService {
    void checkAccount(String account) {
        System.out.println("Checking account: " + account);
    }
}

class BalanceService {
    void checkBalance(int amount) {
        System.out.println("Checking balance for: " + amount);
    }
}

class TransferService {
    void sendMoney(String account, int amount) {
        System.out.println("Sent " + amount + " to " + account);
    }
}

class BankTransferFacade {
    private AccountService accountService = new AccountService();
    private BalanceService balanceService = new BalanceService();
    private TransferService transferService = new TransferService();

    void transfer(String account, int amount) {
        // The caller needs only this one method.
        accountService.checkAccount(account);
        balanceService.checkBalance(amount);
        transferService.sendMoney(account, amount);
    }
}

public class FacadePattern {
    public static void main(String[] args) {
        // The facade handles the three steps.
        BankTransferFacade bank = new BankTransferFacade();
        bank.transfer("ACC101", 500);
    }
}
