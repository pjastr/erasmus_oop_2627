package w8.exceptions.bank;

public class AccountNotFoundException extends BankException {
    public AccountNotFoundException(String number) {
        super("no account " + number);
    }
}
