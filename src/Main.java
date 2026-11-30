import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = ask("Choose: ");
            switch (choice) {
                case "1" -> createAccount();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> transfer();
                case "5" -> showBalance();
                case "6" -> listAccounts();
                case "0" -> running = false;
                default  -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== Bank CLI ===");
        System.out.println("1) Create account");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) Transfer");
        System.out.println("5) Show balance");
        System.out.println("6) List all accounts");
        System.out.println("0) Exit");
    }

    // Helper: print a question, return the typed answer
    private static String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // Helper: keep asking until the user types a real number
    private static double askAmount(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(ask(prompt));
            } catch (NumberFormatException e) {   // exceptions = ch 13, a small preview
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void createAccount() {
        String name = ask("Owner name: ");
        double initial = askAmount("Initial deposit: ");
        if (initial < 0) {
            System.out.println("Initial deposit cannot be negative.");
            return;
        }
        Account account = bank.createAccount(name, initial);
        System.out.println("Created: " + account.describe());
    }

    private static void deposit() {
        Account account = bank.findAccount(ask("Account number: "));
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        if (account.deposit(askAmount("Amount: "))) {
            System.out.println("Done. " + account.describe());
        } else {
            System.out.println("Invalid amount.");
        }
    }

    private static void withdraw() {
        Account account = bank.findAccount(ask("Account number: "));
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        if (account.withdraw(askAmount("Amount: "))) {
            System.out.println("Done. " + account.describe());
        } else {
            System.out.println("Invalid amount or not enough balance.");
        }
    }

    private static void transfer() {
        String from = ask("From account: ");
        String to = ask("To account: ");
        double amount = askAmount("Amount: ");
        if (bank.transfer(from, to, amount)) {
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Transfer failed (check accounts and balance).");
        }
    }

    private static void showBalance() {
        Account account = bank.findAccount(ask("Account number: "));
        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println(account.describe());
        }
    }

    private static void listAccounts() {
        if (bank.getAccounts().isEmpty()) {
            System.out.println("No accounts yet.");
            return;
        }
        for (Account a : bank.getAccounts()) {
            System.out.println(a.describe());
        }
    }
}