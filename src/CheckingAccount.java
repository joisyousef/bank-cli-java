public class CheckingAccount extends BaseAccount {
    private static final double MONTHLY_FEE = 2.00;
    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName,
                           double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if(amount <= 0 || amount > getBalance() + overdraftLimit){
            return false;
        }
        changeBalance(-amount);
        return true;
    }

    @Override
    public void monthEnd() {
        changeBalance(-MONTHLY_FEE);
    }

    @Override
    public String getTypeName() {
        return "Checking";
    }
}