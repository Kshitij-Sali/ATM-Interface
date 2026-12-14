import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();

        // Demo accounts
        accounts.put("1001",
                new Account("1001", "Priya", "1234", 10000));

        accounts.put("1002",
                new Account("1002", "Rahul", "5678", 7500));
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    public boolean transfer(Account sender,
                            String receiverId,
                            double amount) {

        Account receiver = accounts.get(receiverId);

        // Validate receiver
        if (receiver == null) {
            System.out.println("Recipient account not found.");
            return false;
        }

        // Prevent transferring to the same account
        if (sender.getAccountId().equals(receiverId)) {
            System.out.println("Cannot transfer to the same account.");
            return false;
        }

        // Validate amount and balance
        if (amount <= 0) {
            System.out.println("Please enter a valid amount.");
            return false;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient Funds!");
            return false;
        }

        // Perform transfer
        sender.withdraw(amount);
        receiver.deposit(amount);

        // Record transactions for both accounts
        sender.addTransaction(
                new Transaction(
                        "TRANSFER",
                        amount,
                        "Transferred to Account " + receiverId
                )
        );

        receiver.addTransaction(
                new Transaction(
                        "RECEIVED",
                        amount,
                        "Received from Account " + sender.getAccountId()
                )
        );

        System.out.println("Transfer Successful!");
        return true;
    }
}
