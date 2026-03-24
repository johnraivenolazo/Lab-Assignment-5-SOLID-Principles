package solid.order;

public class EmailNotificationService implements NotificationService {
  @Override
  public void send(String recipient, String message) {
    System.out.println("Email notification sent to: " + recipient);
    System.out.println("Message: " + message);
  }
}
