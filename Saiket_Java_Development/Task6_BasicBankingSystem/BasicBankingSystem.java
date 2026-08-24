import java.util.ArrayList;
import java.util.Scanner;

// Parent class
class BankAccount {

    protected String accountHolderName;
    protected double balance;

    protected ArrayList<String> transactionHistory =
            new ArrayList<>();

    public BankAccount(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;

        transactionHistory.add(
                "Account created with balance: Rs. " + balance
        );
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Please enter a valid deposit amount.");
            return;
        }

        balance += amount;

        transactionHistory.add(
                "Deposited: Rs. " + amount
        );

        System.out.println(
                "Rs. " + amount + " deposited successfully."
        );
    }

    public void withdraw(double amount) {

        try {

            if (amount <= 0) {
                throw new Exception("Invalid withdrawal amount.");
            }

            if (amount > balance) {
                throw new Exception("Insufficient balance.");
            }

            balance -= amount;

            transactionHistory.add(
                    "Withdrawn: Rs. " + amount
            );

            System.out.println(
                    "Rs. " + amount + " withdrawn successfully."
            );

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void checkBalance() {
        System.out.println(
                "Current Balance: Rs. " + balance
        );
    }

    public void showTransactionHistory() {

        System.out.println(
                "\n===== TRANSACTION HISTORY ====="
        );

        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {

            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }
}

// Child class demonstrating inheritance
class SavingsAccount extends BankAccount {

    public SavingsAccount(
            String accountHolderName,
            double balance
    ) {
        super(accountHolderName, balance);
    }
}

// Main class
public class BasicBankingSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println(
                "===== BASIC BANKING SYSTEM ====="
        );

        System.out.print(
                "Enter account holder name: "
        );

        String name = scanner.nextLine();

        System.out.print(
                "Enter initial balance: "
        );

        double initialBalance = scanner.nextDouble();

        SavingsAccount account =
                new SavingsAccount(name, initialBalance);

        boolean running = true;

        while (running) {

            System.out.println("\n1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. View Transaction History");
            System.out.println("5. Exit");

            System.out.print(
                    "Choose an option: "
            );

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print(
                            "Enter deposit amount: Rs. "
                    );

                    double depositAmount =
                            scanner.nextDouble();

                    account.deposit(depositAmount);
                    break;

                case 2:
                    System.out.print(
                            "Enter withdrawal amount: Rs. "
                    );

                    double withdrawAmount =
                            scanner.nextDouble();

                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.showTransactionHistory();
                    break;

                case 5:
                    System.out.println(
                            "Thank you for using the Banking System."
                    );

                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid option. Please try again."
                    );
            }
        }

        scanner.close();
    }
}