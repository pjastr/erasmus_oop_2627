package w8.exceptions.bank;

public class BankDemo {
    static void tryTransfer(Bank bank, String from, String to, double amount) {
        try {
            bank.transfer(from, to, amount);
            System.out.println("OK: " + amount + " from " + from + " to " + to);
        } catch (InsufficientFundsException e) {         // specific handler
            System.out.println("missing " + e.getShortfall());
        } catch (BankException e) {                      // all other bank problems
            System.out.println("bank error: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();
        bank.open("A", 100);
        bank.open("B", 0);

        tryTransfer(bank, "A", "B", 30);         // OK: 30.0 from A to B
        tryTransfer(bank, "A", "B", 100);        // missing 30.0
        tryTransfer(bank, "A", "X", 10);         // bank error: no account X
        System.out.println(bank.find("A").getBalance() + " " + bank.find("B").getBalance());

        try {
            tryTransfer(bank, "A", "B", -5);     // not a BankException
        } catch (IllegalArgumentException e) {
            System.out.println("bug in the caller: " + e.getMessage());
        }
    }
}
