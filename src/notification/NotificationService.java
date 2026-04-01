package notification;

public class NotificationService {
    public void sendNotification(String accountNumber, String message) {
        System.out.println("Sending notification to " + accountNumber+ ": " + message);
    }
}
