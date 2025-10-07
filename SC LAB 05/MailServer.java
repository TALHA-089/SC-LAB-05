import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MailServer {
    // Singleton instance
    private static MailServer instance = null;
    
    // Map to store registered clients: username -> MailClient
    private Map<String, MailClient> registeredClients;
    private MailServer() {
        this.registeredClients = new HashMap<>();
    }

    public static MailServer getInstance() {
        if (instance == null) {
            instance = new MailServer();
        }
        return instance;
    }
    public boolean registerClient(MailClient client) {
        if (client == null || client.getUsername() == null || client.getUsername().trim().isEmpty()) {
            System.out.println("Error: Cannot register client with null or empty username");
            return false;
        }
        
        if (this.registeredClients.containsKey(client.getUsername())) {
            System.out.println("Error: Username '" + client.getUsername() + "' is already registered");
            return false;
        }
        
        this.registeredClients.put(client.getUsername(), client);
        System.out.println("Client '" + client.getUsername() + "' registered successfully");
        return true;
    }

    public boolean unregisterClient(String username) {
        if (this.registeredClients.containsKey(username)) {
            this.registeredClients.remove(username);
            System.out.println("Client '" + username + "' unregistered successfully");
            return true;
        }
        System.out.println("Error: Client '" + username + "' not found");
        return false;
    }
    public boolean isValidRecipient(String username) {
        return this.registeredClients.containsKey(username);
    }

    public boolean routeMessage(MailItem mailItem) {
        // Validate mail item
        if (mailItem == null) {
            System.out.println("Error: Cannot route null message");
            return false;
        }
        
        // Validate message content
        if (mailItem.getMessage() == null || mailItem.getMessage().trim().isEmpty()) {
            System.out.println("Error: Cannot send empty message");
            return false;
        }
        
        // Validate recipient
        String recipientUsername = mailItem.getRecipient();
        if (!this.isValidRecipient(recipientUsername)) {
            System.out.println("Error: Recipient '" + recipientUsername + "' not found");
            return false;
        }
        
        // Deliver message to recipient's inbox
        MailClient recipient = this.registeredClients.get(recipientUsername);
        recipient.receiveMessage(mailItem);
        
        System.out.println("Message delivered from '" + mailItem.getSender() + 
                         "' to '" + recipientUsername + "'");
        return true;
    }
    public List<String> getRegisteredUsernames() {
        return new ArrayList<>(this.registeredClients.keySet());
    }
    public int getClientCount() {
        return this.registeredClients.size();
    }
    public MailClient getClient(String username) {
        return this.registeredClients.get(username);
    }
}