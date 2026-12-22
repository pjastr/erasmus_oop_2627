package w7.notifications;

import java.util.List;

public interface Notifier {                      // lecture 6: a class, now a contract
    void send(String to, String message);

    // void sendAll(List<String> recipients, String message);
    // abstract version -> error: EmailNotifier is not abstract and does not
    // override abstract method sendAll(List<String>,String) in Notifier

    default void sendAll(List<String> recipients, String message) {   // Java 8+
        for (String to : recipients) {
            send(to, message);
        }
    }
}
