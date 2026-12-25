
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        if (getRecipient() == null) {
            return false;
        }

        int atPosition = getRecipient().indexOf('@');

        return atPosition >= 0
                && getRecipient().indexOf('.', atPosition + 1) > atPosition;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
