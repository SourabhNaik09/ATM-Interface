import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("=== Welcome to Java ATM ===");
        System.out.print("Enter User ID: ");
        String userId = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        User user = bank.authenticateUser(userId, pin);
        if (user == null) {
            System.out.println("Invalid User ID or PIN. Exiting.");
            sc.close();
            return;
        }
        System.out.println("\nLogin successful!\n");
        boolean quit = false;
        while (!quit) {
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            switch (choice) {
                case 1:
                    user.getAccount().printTransactionHistory();
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    sc.nextLine();
                    user.getAccount().withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    sc.nextLine();
                    user.getAccount().deposit(depositAmount);
                    break;
                case 4:
                    System.out.print("Enter recipient's User ID: ");
                    String recipientId = sc.nextLine();
                    User recipient = bank.findUser(recipientId);
                    if (recipient == null) {
                        System.out.println("Recipient not found.");
                    } else {
                        System.out.print("Enter amount to transfer: ");
                        double transferAmount = sc.nextDouble();
                        sc.nextLine();
                        user.getAccount().transfer(recipient.getAccount(), transferAmount);
                    }
                    break;
                case 5:
                    quit = true;
                    System.out.println("Thank you for using ATM.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
        sc.close();
    }
}
