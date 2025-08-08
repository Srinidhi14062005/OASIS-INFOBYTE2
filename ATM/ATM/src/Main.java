import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                Account user = new Account("Nidhi", "1234", 1000.0);
                TransactionHistory history = new TransactionHistory();
                ATMOperations atm = new ATMOperations(user, history);

                System.out.println("Welcome to the ATM");
                System.out.print("Enter User ID: ");
                String userId = scanner.nextLine();

                System.out.print("Enter PIN: ");
                String userPin = scanner.nextLine();

                if (user.authenticate(userId, userPin)) {
                    int choice;
                    do {
                        System.out.println("\nATM Menu:");
                        System.out.println("1. View Transaction History");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Deposit");
                        System.out.println("4. Transfer");
                        System.out.println("5. Check Balance");
                        System.out.println("6. Quit");
                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1:
                                history.printHistory();
                                break;
                            case 2:
                                atm.withdraw();
                                break;
                            case 3:
                                atm.deposit();
                                break;
                            case 4:
                                atm.transfer();
                                break;
                            case 5:
                                atm.checkBalance();  // New option added here
                                break;
                            case 6:
                                System.out.println("Thank you for using the ATM. Goodbye!");
                                break;
                            default:
                                System.out.println("Invalid choice. Try again.");
                        }
                    } while (choice != 6);
                } else {
                    System.out.println("Authentication Failed. Exiting.");
                }

                scanner.close();

    }
}