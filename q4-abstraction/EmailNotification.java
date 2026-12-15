// Name: Robert Mensah | ID: 22454304 | Q4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }
        int at = getRecipient().indexOf('@');
        int dot = getRecipient().indexOf('.', at + 1);
        return at >= 0 && dot >= 0;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "EMAIL scheduled for " + dateTime + " to " + getRecipient();
    }
}
