public class MailItem {
    // Private fields for encapsulation
    private String sender;
    private String recipient;
    private String message;

    public MailItem(String sender, String recipient, String message) {
        this.sender = sender;
        this.recipient = recipient;
        this.message = message;
    }

    public String getSender() {
        return this.sender;
    }

    public String getRecipient() {
        return this.recipient;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return String.format("From: %s\nTo: %s\nMessage: %s", 
                           this.sender, this.recipient, this.message);
    }
}