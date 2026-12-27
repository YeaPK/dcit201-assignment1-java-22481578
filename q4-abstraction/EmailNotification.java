// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 4: Abstraction (Student Notification Service)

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
        // indexOf returns -1 when the character is not found
        int at = getRecipient().indexOf('@');
        // The second indexOf starts looking for the dot from the @ onwards
        return at != -1 && getRecipient().indexOf('.', at) != -1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
