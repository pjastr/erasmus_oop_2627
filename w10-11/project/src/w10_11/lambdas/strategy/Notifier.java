package w10_11.lambdas.strategy;

import java.util.List;

public interface Notifier {                      // lecture 7: also functional!
    void send(String to, String message);

    default void sendAll(List<String> recipients, String message) {
        for (String to : recipients) {
            send(to, message);
        }
    }
}
