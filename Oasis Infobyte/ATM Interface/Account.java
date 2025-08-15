import java.util.ArrayList;

public class Account {
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account() {
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction(amount, "Withdraw"));
        System.out.println("Withdraw successful. Current balance: " + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction(amount, "Deposit"));
        System.out.println("Deposit successful. Current balance: " + balance);
    }

    public void transfer(Account toAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        this.balance -= amount;
        toAccount.balance += amount;
        this.transactions.add(new Transaction(amount, "Transfer Sent"));
        toAccount.transactions.add(new Transaction(amount, "Transfer Received"));
        System.out.println("Transfer successful. Your balance: " + this.balance);
    }

    public void printTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("---- Transaction History ----");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
