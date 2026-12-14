import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;

    public ATM(Bank bank, Scanner sc) {
        this.bank = bank;
        this.sc = sc;
    }

    // User authentication
    public Account login() {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("\nEnter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account account = bank.getAccount(userId);

            if (account != null && account.authenticate(pin)) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, "
                        + account.getAccountHolder() + "!");

                return account;
            }

            attempts++;

            System.out.println("Invalid User ID or PIN!");

            System.out.println("Attempts remaining: "
                    + (3 - attempts));
        }

        System.out.println("\nMaximum login attempts exceeded.");
        System.out.println("Access Denied!");

        return null;
    }

    // Display ATM menu
    public void showMenu() {

        System.out.println("\n========== ATM MENU ==========");
        System.out.println("1. Transaction History");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Check Balance");
        System.out.println("6. Quit");
        System.out.println("==============================");
    }

    // Read a valid positive amount
    private double readAmount() {

        while (true) {

            System.out.print("Enter Amount: ");
            String input = sc.nextLine();

            try {
                double amount = Double.parseDouble(input);

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                }

                System.out.println(
                        "Please enter a valid positive amount."
                );

            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Try again.");
            }
        }
    }

    // Display transaction history
    private void showTransactionHistory(Account account) {

        ArrayList<Transaction> history =
                account.getTransactions();

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (history.isEmpty()) {
            System.out.println("No transactions available.");
        } else {

            System.out.printf(
                    "%-12s | %-13s | %-35s | %s%n",
                    "TYPE", "AMOUNT", "DESCRIPTION", "DATE & TIME"
            );

            System.out.println(
                    "--------------------------------------------------------------------------"
            );

            for (Transaction transaction : history) {
                System.out.println(transaction);
            }
        }

        System.out.println("=========================================");
    }

    // Withdraw money
    private void withdraw(Account account) {

        double amount = readAmount();

        if (account.getBalance() < amount) {
            System.out.println("Insufficient Funds!");
            return;
        }

        if (account.withdraw(amount)) {

            account.addTransaction(
                    new Transaction(
                            "WITHDRAW",
                            amount,
                            "Cash withdrawal"
                    )
            );

            System.out.println("Withdrawal Successful!");
            System.out.printf("Remaining Balance: Rs. %.2f%n",
                    account.getBalance());
        }
    }

    // Deposit money
    private void deposit(Account account) {

        double amount = readAmount();

        if (account.deposit(amount)) {

            account.addTransaction(
                    new Transaction(
                            "DEPOSIT",
                            amount,
                            "Cash deposit"
                    )
            );

            System.out.println("Deposit Successful!");
            System.out.printf("Updated Balance: Rs. %.2f%n",
                    account.getBalance());
        }
    }

    // Transfer money
    private void transfer(Account account) {

        System.out.print("Enter Recipient Account ID: ");
        String receiverId = sc.nextLine();

        double amount = readAmount();

        bank.transfer(account, receiverId, amount);

        System.out.printf("Available Balance: Rs. %.2f%n",
                account.getBalance());
    }

    private void checkBalance(Account account) {

        System.out.println("\n========== ACCOUNT BALANCE ==========");
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Account ID: " + account.getAccountId());

        System.out.printf("Available Balance: Rs. %.2f%n",
                account.getBalance());

        System.out.println("=====================================");
    }

    // Run ATM operations
    public void start() {

        Account account = login();

        if (account == null) {
            return;
        }

        boolean running = true;

        while (running) {

            showMenu();

            System.out.print("Enter Your Choice: ");
            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            switch (choice) {

                case 1:
                    showTransactionHistory(account);
                    break;

                case 2:
                    withdraw(account);
                    break;

                case 3:
                    deposit(account);
                    break;

                case 4:
                    transfer(account);
                    break;

                case 5:
                    checkBalance(account);
                    break;

                case 6:
                    System.out.println("\nThank you for using our ATM!");
                    System.out.println("Have a nice day!");
                    running = false;
                    break;


                default:
                    System.out.println(
                            "Invalid option! Please choose 1-5."
                    );
            }
        }
    }
}