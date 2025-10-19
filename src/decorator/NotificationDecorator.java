package decorator;

public abstract class NotificationDecorator implements Notification {
    protected Notification decoratedNotification;

    public NotificationDecorator(Notification notification) {
        this.decoratedNotification = notification;
    }

    @Override
    public void send(String message) {
        decoratedNotification.send(message);
    }

    @Override
    public String getDescription() {
        return decoratedNotification.getDescription();
    }
}