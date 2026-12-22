package w7.composition;

import java.util.Objects;
import w7.notifications.Notifier;

public class SignatureNotifier implements Notifier {
    private final Notifier inner;
    private final String signature;

    public SignatureNotifier(Notifier inner, String signature) {
        this.inner = Objects.requireNonNull(inner);
        this.signature = signature;
    }

    @Override
    public void send(String to, String message) {
        inner.send(to, message + " -- " + signature);    // changes the message
    }
}
