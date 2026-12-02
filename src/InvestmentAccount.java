import java.util.Random;

public class InvestmentAccount extends BaseAccount {
    private static final double MAX_SWING = 0.05;
    private final Random random = new Random();

    public InvestmentAccount(String accountNumber, String ownerName,
                          double initialBalance  ) {
        super(accountNumber, ownerName, initialBalance);
    }

    @Override
    public void monthEnd() {
        double swing = (random.nextDouble() * 2 - 1) * MAX_SWING;
        changeBalance(getBalance() * swing);
    }
    @Override
    public String getTypeName() {
        return "Investment";
    }

}