// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARS_PER_PART = 160;
    private static final double COST_PER_PART = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        // Dividing by 160.0 (not 160) keeps the decimals, then ceil rounds up:
        // 160 characters = 1 part, 161 characters = 2 parts
        double parts = Math.ceil(getMessage().length() / (double) CHARS_PER_PART);
        return parts * COST_PER_PART;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
