public class SavingsAccount extends BaseAccount {
    private final double intersetRate;

    public SavingsAccount(String accountNumber, String ownerName,
                          double initialBalance, double intersetRate  ) {
        super(accountNumber, ownerName, initialBalance);
        this.intersetRate = intersetRate;
    }

    @Override
    public void monthEnd(){
        changeBalance(getBalance() * intersetRate / 12);
    }

    @Override
    public String getTypeName() {
        return "Savings";
    }
}