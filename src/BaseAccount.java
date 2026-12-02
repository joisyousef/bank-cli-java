public abstract class BaseAccount implements Account {
    private final String accountNumber;
    private final String ownerName;
    private double balance;

    public BaseAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }
    @Override
    public String getAccountNumber() { return accountNumber; }

    @Override
    public String getOwnerName() { return ownerName; }

    @Override
    public double getBalance() { return balance; }

    @Override
    public boolean deposit(double amount) {
        if(amount < 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    @Override
    public boolean withdraw(double amount) {
        if(amount <= 0 || amount > balance){
            return false;
        }
        balance -= amount;
        return true;
    }

    protected void changeBalance(double delta) {
        balance += delta;
    }

    public abstract String getTypeName();

    @Override
    public String describe(){
        return getTypeName() + " | " + accountNumber + " | " + ownerName
                + " | balance:" + String.format("%.2f", balance);
    }
}