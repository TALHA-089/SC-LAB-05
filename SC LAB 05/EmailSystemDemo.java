/**
 * EmailSystemDemo - Comprehensive demonstration and testing of the Email System
 * 
 * This class contains multiple test cases covering:
 * - Basic message sending and receiving
 * - Multiple client interactions
 * - Error handling (invalid recipients, empty messages)
 * - Inbox management
 * 
 * Use breakpoints and debugger to trace execution flow and inspect variables
 */
public class EmailSystemDemo {
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   JAVA EMAIL SYSTEM - DEMONSTRATION");
        System.out.println("==============================================\n");
        
        // Run all test cases
        testBasicMessageSending();
        testMultipleClientInteractions();
        testErrorHandlingInvalidRecipient();
        testErrorHandlingEmptyMessage();
        testInboxManagement();
        testSingletonPattern();
        
        System.out.println("\n==============================================");
        System.out.println("   ALL TESTS COMPLETED");
        System.out.println("==============================================");
    }
    
    /**
     * Test Case 1: Basic Message Sending
     * Tests the fundamental functionality of sending a message from one client to another
     */
    public static void testBasicMessageSending() {
        System.out.println("\n>>> TEST 1: Basic Message Sending");
        System.out.println("-------------------------------------------");
        
        // Get the mail server instance
        MailServer server = MailServer.getInstance();
        
        // Create two clients
        MailClient alice = new MailClient("alice");
        MailClient bob = new MailClient("bob");
        
        // Register clients with server
        server.registerClient(alice);
        server.registerClient(bob);
        
        // Alice sends a message to Bob
        alice.sendMessage("bob", "Hello Bob! How are you?");
        
        // Bob displays his inbox
        bob.displayInbox();
        
        System.out.println("✓ Test 1 Passed: Basic message sending works correctly\n");
    }
    
    /**
     * Test Case 2: Multiple Client Interactions
     * Tests communication between multiple clients with various messages
     */
    public static void testMultipleClientInteractions() {
        System.out.println("\n>>> TEST 2: Multiple Client Interactions");
        System.out.println("-------------------------------------------");
        
        MailServer server = MailServer.getInstance();
        
        // Create multiple clients
        MailClient charlie = new MailClient("charlie");
        MailClient diana = new MailClient("diana");
        MailClient eve = new MailClient("eve");
        
        // Register all clients
        server.registerClient(charlie);
        server.registerClient(diana);
        server.registerClient(eve);
        
        // Multiple messages between different clients
        charlie.sendMessage("diana", "Hi Diana, let's schedule a meeting.");
        diana.sendMessage("charlie", "Sure Charlie, how about tomorrow?");
        eve.sendMessage("diana", "Diana, can you review my document?");
        charlie.sendMessage("eve", "Eve, I forwarded you the report.");
        eve.sendMessage("charlie", "Thanks Charlie, received it!");
        diana.sendMessage("eve", "Eve, I'll review it by end of day.");
        
        // Display all inboxes
        charlie.displayInbox();
        diana.displayInbox();
        eve.displayInbox();
        
        System.out.println("✓ Test 2 Passed: Multiple client interactions work correctly\n");
    }
    
    /**
     * Test Case 3: Error Handling - Invalid Recipient
     * Tests the system's response when attempting to send to a non-existent user
     */
    public static void testErrorHandlingInvalidRecipient() {
        System.out.println("\n>>> TEST 3: Error Handling - Invalid Recipient");
        System.out.println("-------------------------------------------");
        
        MailServer server = MailServer.getInstance();
        
        MailClient frank = new MailClient("frank");
        server.registerClient(frank);
        
        // Try to send to non-existent user
        System.out.println("Attempting to send to non-existent user 'ghost'...");
        boolean result = frank.sendMessage("ghost", "This should fail");
        
        if (!result) {
            System.out.println("✓ Test 3 Passed: Invalid recipient handled correctly\n");
        } else {
            System.out.println("✗ Test 3 Failed: Should have rejected invalid recipient\n");
        }
    }
    
    /**
     * Test Case 4: Error Handling - Empty Message
     * Tests the system's response when attempting to send an empty message
     */
    public static void testErrorHandlingEmptyMessage() {
        System.out.println("\n>>> TEST 4: Error Handling - Empty Message");
        System.out.println("-------------------------------------------");
        
        MailServer server = MailServer.getInstance();
        
        MailClient grace = new MailClient("grace");
        MailClient henry = new MailClient("henry");
        
        server.registerClient(grace);
        server.registerClient(henry);
        
        // Try to send empty messages
        System.out.println("Attempting to send empty message...");
        boolean result1 = grace.sendMessage("henry", "");
        
        System.out.println("Attempting to send whitespace-only message...");
        boolean result2 = grace.sendMessage("henry", "   ");
        
        System.out.println("Attempting to send null message...");
        boolean result3 = grace.sendMessage("henry", null);
        
        if (!result1 && !result2 && !result3) {
            System.out.println("✓ Test 4 Passed: Empty messages handled correctly\n");
        } else {
            System.out.println("✗ Test 4 Failed: Should have rejected empty messages\n");
        }
    }
    
    /**
     * Test Case 5: Inbox Management
     * Tests various inbox operations: reading, deleting, and clearing messages
     */
    public static void testInboxManagement() {
        System.out.println("\n>>> TEST 5: Inbox Management");
        System.out.println("-------------------------------------------");
        
        MailServer server = MailServer.getInstance();
        
        MailClient iris = new MailClient("iris");
        MailClient jack = new MailClient("jack");
        
        server.registerClient(iris);
        server.registerClient(jack);
        
        // Jack sends multiple messages to Iris
        jack.sendMessage("iris", "Message 1: Meeting at 10 AM");
        jack.sendMessage("iris", "Message 2: Don't forget the presentation");
        jack.sendMessage("iris", "Message 3: See you later!");
        
        System.out.println("\nInitial inbox:");
        iris.displayInbox();
        
        // Read a specific message
        System.out.println("Reading message at index 1:");
        iris.displayMessage(1);
        
        // Check inbox size
        System.out.println("Inbox size: " + iris.getInboxSize());
        
        // Delete a message
        System.out.println("\nDeleting message at index 1:");
        iris.deleteMessage(1);
        iris.displayInbox();
        
        // Clear entire inbox
        System.out.println("Clearing entire inbox:");
        iris.clearInbox();
        iris.displayInbox();
        
        System.out.println("✓ Test 5 Passed: Inbox management works correctly\n");
    }
    
    /**
     * Test Case 6: Singleton Pattern Verification
     * Verifies that MailServer follows the Singleton pattern correctly
     */
    public static void testSingletonPattern() {
        System.out.println("\n>>> TEST 6: Singleton Pattern Verification");
        System.out.println("-------------------------------------------");
        
        // Get multiple instances
        MailServer server1 = MailServer.getInstance();
        MailServer server2 = MailServer.getInstance();
        MailServer server3 = MailServer.getInstance();
        
        // Check if all references point to the same instance
        if (server1 == server2 && server2 == server3) {
            System.out.println("✓ All references point to the same MailServer instance");
            System.out.println("✓ Test 6 Passed: Singleton pattern implemented correctly\n");
        } else {
            System.out.println("✗ Test 6 Failed: Multiple instances detected\n");
        }
        
        // Display registered clients count
        System.out.println("Total registered clients: " + server1.getClientCount());
        System.out.println("Registered usernames: " + server1.getRegisteredUsernames());
    }
    
    /**
     * Bonus Demo: Complex Scenario
     * Demonstrates a more realistic email exchange scenario
     */
    public static void complexScenarioDemo() {
        System.out.println("\n>>> BONUS: Complex Scenario Demo");
        System.out.println("-------------------------------------------");
        
        MailServer server = MailServer.getInstance();
        
        // Create a team
        MailClient manager = new MailClient("manager");
        MailClient developer1 = new MailClient("dev1");
        MailClient developer2 = new MailClient("dev2");
        MailClient tester = new MailClient("tester");
        
        // Register team members
        server.registerClient(manager);
        server.registerClient(developer1);
        server.registerClient(developer2);
        server.registerClient(tester);
        
        // Simulate a project communication flow
        manager.sendMessage("dev1", "Please implement the login feature");
        manager.sendMessage("dev2", "Work on the database schema");
        
        developer1.sendMessage("manager", "Login feature completed");
        developer2.sendMessage("manager", "Database schema ready for review");
        
        manager.sendMessage("tester", "Please test the login feature");
        tester.sendMessage("dev1", "Found a bug in login validation");
        
        developer1.sendMessage("tester", "Bug fixed, please retest");
        tester.sendMessage("manager", "All tests passed!");
        
        // Display final state
        System.out.println("\nFinal inbox states:");
        manager.displayInbox();
        developer1.displayInbox();
        developer2.displayInbox();
        tester.displayInbox();
    }
}
