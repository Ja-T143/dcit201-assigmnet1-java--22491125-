
public class EmailNotification {

    private final String recipient;
    private final String message;

    public EmailNotification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getChannel() {
        return "Email";
    }

    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        if (at <= 0) {
            return false;
        }
        int dot = r.indexOf('.', at);
        return dot > at + 1 && dot < r.length() - 1;
    }

    public double getCost() {
        return 0.0;
    }

    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}