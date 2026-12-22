package w7.notifications;

import java.util.List;

public class NotificationDemo {
    public static void main(String[] args) {
        NotificationService service = new NotificationService(
                List.of(new EmailNotifier(), new SmsNotifier()));
        service.broadcast(List.of("anna", "piotr"), "Lecture 7 starts at 10:15");
    }
}
