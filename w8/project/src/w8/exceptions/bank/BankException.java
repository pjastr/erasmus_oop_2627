package w8.exceptions.bank;

public class BankException extends Exception {   // checked: the caller must react
    public BankException(String message) {
        super(message);
    }

    public BankException(String message, Throwable cause) {
        super(message, cause);
    }
}
