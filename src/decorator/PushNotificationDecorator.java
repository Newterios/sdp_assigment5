package decorator;

public class PushNotificationDecorator extends NotificationDecorator {
    public PushNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        sendPush(message);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Push";
    }

    private void sendPush(String message) {
        System.out.println("Sending push notification: " + message);
    }
}