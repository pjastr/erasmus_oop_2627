package w7.notifications;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String to, String message) {
        System.out.println("e-mail to " + to + "@example.com: " + message);
    }
}
