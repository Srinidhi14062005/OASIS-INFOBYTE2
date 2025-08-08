import java.util.Scanner;

public class ATMOperations {
    private Account account;
    private TransactionHistory history;
    private Scanner scanner;

    public ATMOperations(Account acc, TransactionHistory hist) {
        this.account = acc;
        this.history = hist;
        this.scanner = new Scanner(System.in);
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        if (amount > 0 && account.hasSufficientBalance(amount)) {
            account.withdraw(amount);
            history.addTransaction("Withdraw", amount);
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Invalid or Insufficient balance.");
        }
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        if (amount > 0) {
            account.deposit(amount);
            history.addTransaction("Deposit", amount);
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void transfer() {
        System.out.print("Enter recipient account number: ");
        String recipient = scanner.next(); // Dummy input
        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();

        if (amount > 0 && account.hasSufficientBalance(amount)) {
            account.withdraw(amount);
            history.addTransaction("Transfer to " + recipient, amount);
            System.out.println("Transferred $" + amount + " to " + recipient);
        } else {
            System.out.println("Invalid amount or Insufficient funds.");
        }
    }
    public void checkBalance() {
        System.out.printf("Your current balance is: $%.2f%n", account.getBalance());
    }
}