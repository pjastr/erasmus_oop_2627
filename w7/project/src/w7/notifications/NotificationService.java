package w7.notifications;

import java.util.List;

public class NotificationService {
    private final List<Notifier> channels;       // interface type only

    public NotificationService(List<Notifier> channels) {
        this.channels = List.copyOf(channels);
    }

    public void broadcast(List<String> recipients, String message) {
        for (Notifier channel : channels) {
            channel.sendAll(recipients, message);    // default method
        }
    }
}
