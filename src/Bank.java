import java.util.ArrayList;

public class Bank {
    private final ArrayList<Account> accounts = new ArrayList<>();
    private int nextNumber = 1001;

    public Account createSavings(String ownerName, double initialDeposit) {
        Account account = new SavingsAccount(nextAccountNumber(), ownerName, initialDeposit, 0.03);
        accounts.add(account);
        return account;
    }

    public Account createChecking(String ownerName, double initialDeposit) {
        Account account = new CheckingAccount(nextAccountNumber(), ownerName, initialDeposit, 500.00);
        accounts.add(account);
        return account;
    }

    private String nextAccountNumber() {
        String number = "AC" + nextNumber;
        nextNumber++;
        return number;
    }

    public Account findAccount(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    public boolean transfer(String fromNumber, String toNumber, double amount) {
        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);
        if (from == null || to == null || from == to) {
            return false;
        }
        if (!from.withdraw(amount)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    // POLYMORPHISM: same call, different behavior per account type
    public void runMonthEnd() {
        for (Account a : accounts) {
            a.monthEnd();
        }
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
    public Account createInvestment(String ownerName, double initialDeposit) {
        Account account = new InvestmentAccount(nextAccountNumber(), ownerName, initialDeposit);
        accounts.add(account);
        return account;
    }
}