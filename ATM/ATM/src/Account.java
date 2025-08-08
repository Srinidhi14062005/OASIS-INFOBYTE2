public class Account {
    private String userId;
    private String pin;
    private double balance;

    public Account(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean authenticate(String id, String userPin) {
        return this.userId.equals(id) && this.pin.equals(userPin);
    }

    public double getBalance() {
        return this.balance;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public boolean hasSufficientBalance(double amount) {
        return this.balance >= amount;
    }
}
