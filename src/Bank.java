import java.util.ArrayList;

public class Bank {
    private final ArrayList<Account> accounts = new ArrayList<>();
    private int nextNumber = 1001;

    public Account createAccount(String ownerName, double initialDeposit){
        Account account = new Account("AC" + nextNumber, ownerName, initialDeposit);
        nextNumber++;
        accounts.add(account);
        return account;
    }

    public Account findAccount(String accountNumber){
        for (Account a : accounts){
            if (a.getAccountNumber().equalsIgnoreCase(accountNumber)) {
            return a;
            }
        }
        return null;
    }

    public boolean transfer(String fromNumber, String toNumber, double amount){
        Account from = findAccount(fromNumber);
        Account to = findAccount((toNumber));

        if(from != null && to != null){
            return false;
        }

        if(!from.withdraw(amount)){
            return false;
        }

        to.deposit(amount);
        return true;
    }

    public ArrayList<Account> getAccounts(){
        return accounts;
    }
}