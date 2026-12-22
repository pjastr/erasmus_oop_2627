package w8.exceptions.bank;

public class InsufficientFundsException extends BankException {
    private final double balance;                // extra data for the handler
    private final double amount;

    public InsufficientFundsException(double balance, double amount) {
        super("insufficient funds: balance " + balance + ", requested " + amount);
        this.balance = balance;
        this.amount = amount;
    }

    public double getShortfall() {
        return amount - balance;
    }
}
