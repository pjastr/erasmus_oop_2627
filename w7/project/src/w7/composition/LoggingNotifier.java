package w7.composition;

import java.util.Objects;
import w7.notifications.Notifier;

public class LoggingNotifier implements Notifier {   // IS a Notifier...
    private final Notifier inner;                    // ...and HAS a Notifier

    public LoggingNotifier(Notifier inner) {
        this.inner = Objects.requireNonNull(inner);
    }

    @Override
    public void send(String to, String message) {
        System.out.println("[log] message for " + to);
        inner.send(to, message);                     // delegation
    }
}
