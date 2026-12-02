public interface Account {
    String getAccountNumber();
    String getOwnerName();
    double getBalance();
    boolean deposit(double amount);
    boolean withdraw(double amount);
    void monthEnd();
    String describe();
    default boolean isOverdrawn() {
        return getBalance() < 0;
    }
}