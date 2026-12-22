package w8.exceptions.bank;

public class Account {
    private final String number;
    private double balance;

    public Account(String number, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("negative balance: " + balance);
        }
        this.number = number;
        this.balance = balance;
    }

    public String getNumber() { return number; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        requirePositive(amount);
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        requirePositive(amount);                 // unchecked: a programming error
        if (amount > balance) {
            throw new InsufficientFundsException(balance, amount);   // checked
        }
        balance -= amount;
    }

    private static void requirePositive(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive: " + amount);
        }
    }
}
