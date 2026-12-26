/**
 * Name: <Asaamoah Joana Twenewaa>
 * Student ID: <22491125>
 * Question 4: Abstraction (Student Notification Service)
 */
public abstract class Notification {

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

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient for " + getChannel();
        }
        String preview = message;
        if (preview.length() > 30) {
            preview = preview.substring(0, 30) + "...";
        }
        return getChannel() + " to " + recipient + " [" + preview
                + "] cost GHS " + String.format("%.2f", getCost());
    }
}