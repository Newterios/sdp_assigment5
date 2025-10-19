package decorator;

public class SMSNotificationDecorator extends NotificationDecorator {
    public SMSNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        sendSMS(message);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + SMS";
    }

    private void sendSMS(String message) {
        System.out.println("Sending SMS: " + message);
    }
}