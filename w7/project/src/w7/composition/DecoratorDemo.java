package w7.composition;

import java.util.List;
import w7.notifications.EmailNotifier;
import w7.notifications.Notifier;
import w7.notifications.SmsNotifier;

public class DecoratorDemo {
    public static void main(String[] args) {
        Notifier sms = new LoggingNotifier(
                new SignatureNotifier(new SmsNotifier(), "Dean's Office"));
        Notifier email = new SignatureNotifier(new EmailNotifier(), "Dean's Office");

        for (Notifier n : List.of(sms, email)) {     // combined at runtime
            n.send("anna", "Exam moved to room 101");
        }
    }
}
