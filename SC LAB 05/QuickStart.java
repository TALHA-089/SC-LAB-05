/**
 * QuickStart - Simple example to get started with the Email System
 * 
 * This is a minimal example showing how to use the email system.
 * For comprehensive testing, see EmailSystemDemo.java
 */
public class QuickStart {
    
    public static void main(String[] args) {
        System.out.println("=== Quick Start: Java Email System ===\n");
        
        // Step 1: Get the mail server (Singleton pattern)
        MailServer server = MailServer.getInstance();
        System.out.println("✓ Mail server initialized\n");
        
        // Step 2: Create clients
        MailClient Talha = new MailClient("Talha");
        MailClient Arham = new MailClient("Arham");
        MailClient Qayyum = new MailClient("Qayyum");
        System.out.println("✓ Clients created\n");
        
        // Step 3: Register clients with the server
        server.registerClient(Talha);
        server.registerClient(Arham);
        server.registerClient(Qayyum);
        System.out.println();
        
        // Step 4: Send some messages
        System.out.println("--- Sending Messages ---");
        Talha.sendMessage("Arham", "Hey Arham, are you free for lunch?");
        Arham.sendMessage("Talha", "Sure Talha! Let's meet at noon.");
        Qayyum.sendMessage("Arham", "Arham, can you help me with the project?");
        System.out.println();
        
        // Step 5: Display inboxes
        Talha.displayInbox();
        Arham.displayInbox();
        Qayyum.displayInbox();
        
        // Step 6: Demonstrate inbox operations
        System.out.println("--- Inbox Operations ---");
        System.out.println("Arham's inbox size: " + Arham.getInboxSize());
        System.out.println("Reading Arham's first message:");
        Arham.displayMessage(0);
        
        // Step 7: Show error handling
        System.out.println("--- Error Handling Demo ---");
        Talha.sendMessage("nonexistent", "This will fail");
        Talha.sendMessage("Arham", "");
        
        System.out.println("\n=== Quick Start Complete! ===");
        System.out.println("See EmailSystemDemo.java for comprehensive testing.");
    }
}
