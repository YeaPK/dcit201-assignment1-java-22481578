// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 4: Abstraction (Student Notification Service)

// Does not implement Schedulable, so scheduleAll() will skip it
public class PushNotification extends Notification {

    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
