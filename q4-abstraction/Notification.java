// Name: Papa Kow Ashun-Staffiere
// Student ID: 22481578
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {

    private static final int PREVIEW_LENGTH = 30;

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel must provide its own version of these three
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel sends in the same way, and no subclass can change it
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > PREVIEW_LENGTH) {
            preview = message.substring(0, PREVIEW_LENGTH) + "...";
        }
        return String.format("%s to %s: %s (GHS %.2f)", getChannel(), recipient, preview, getCost());
    }
}
