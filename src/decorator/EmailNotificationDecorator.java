package decorator;

public class EmailNotificationDecorator extends NotificationDecorator {
    public EmailNotificationDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        sendEmail(message);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Email";
    }

    private void sendEmail(String message) {
        System.out.println("Sending email: " + message);
    }
}