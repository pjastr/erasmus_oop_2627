package w8.exceptions.bank;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public void open(String number, double balance) {
        accounts.put(number, new Account(number, balance));
    }

    public Account find(String number) throws AccountNotFoundException {
        Account account = accounts.get(number);
        if (account == null) {
            throw new AccountNotFoundException(number);
        }
        return account;
    }

    public void transfer(String from, String to, double amount) throws BankException {
        Account source = find(from);             // may throw: nothing changed yet
        Account target = find(to);
        source.withdraw(amount);                 // may throw: nothing changed yet
        target.deposit(amount);
    }
}
