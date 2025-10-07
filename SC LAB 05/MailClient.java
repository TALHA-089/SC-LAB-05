import java.util.ArrayList;
import java.util.List;

public class MailClient {
    // Private fields for encapsulation
    private String username;
    private List<MailItem> inbox;
    private MailServer mailServer;

    public MailClient(String username) {
        this.username = username;
        this.inbox = new ArrayList<>();
        this.mailServer = MailServer.getInstance();
    }

    public String getUsername() {
        return this.username;
    }

    public boolean sendMessage(String recipientUsername, String message) {
        // Validate inputs
        if (recipientUsername == null || recipientUsername.trim().isEmpty()) {
            System.out.println("Error: Recipient username cannot be empty");
            return false;
        }
        
        if (message == null || message.trim().isEmpty()) {
            System.out.println("Error: Message cannot be empty");
            return false;
        }
        
        // Create mail item
        MailItem mailItem = new MailItem(this.username, recipientUsername, message);
        
        // Route through server
        return this.mailServer.routeMessage(mailItem);
    }
    public void receiveMessage(MailItem mailItem) {
        if (mailItem != null) {
            this.inbox.add(mailItem);
        }
    }
    public int getInboxSize() {
        return this.inbox.size();
    }
    public boolean isInboxEmpty() {
        return this.inbox.isEmpty();
    }

    public MailItem getMessage(int index) {
        if (index >= 0 && index < this.inbox.size()) {
            return this.inbox.get(index);
        }
        System.out.println("Error: Invalid message index");
        return null;
    }

    public List<MailItem> getAllMessages() {
        return new ArrayList<>(this.inbox);
    }
    public void displayInbox() {
        System.out.println("\n========================================");
        System.out.println("Inbox for: " + this.username);
        System.out.println("========================================");
        
        if (this.inbox.isEmpty()) {
            System.out.println("No messages in inbox.");
        } else {
            System.out.println("Total messages: " + this.inbox.size());
            System.out.println("----------------------------------------");
            
            for (int i = 0; i < this.inbox.size(); i++) {
                MailItem mail = this.inbox.get(i);
                System.out.println("\nMessage #" + (i + 1));
                System.out.println(mail.toString());
                System.out.println("----------------------------------------");
            }
        }
        System.out.println();
    }

    public void displayMessage(int index) {
        MailItem mail = this.getMessage(index);
        if (mail != null) {
            System.out.println("\n========================================");
            System.out.println("Message Details");
            System.out.println("========================================");
            System.out.println(mail.toString());
            System.out.println("========================================\n");
        }
    }
    public void clearInbox() {
        this.inbox.clear();
        System.out.println("Inbox cleared for user: " + this.username);
    }

    public boolean deleteMessage(int index) {
        if (index >= 0 && index < this.inbox.size()) {
            this.inbox.remove(index);
            System.out.println("Message deleted successfully");
            return true;
        }
        System.out.println("Error: Invalid message index");
        return false;
    }
}