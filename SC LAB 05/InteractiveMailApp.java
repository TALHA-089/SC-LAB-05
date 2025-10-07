import java.util.List;
import java.util.Scanner;

public class InteractiveMailApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MailServer server = MailServer.getInstance();
    private static MailClient activeUser = null;

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("        JAVA EMAIL SYSTEM – MAIN MENU");
        System.out.println("============================================\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Select an option: ");

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    listUsers();
                    break;
                case 3:
                    selectActiveUser();
                    break;
                case 4:
                    sendMessage();
                    break;
                case 5:
                    showInbox();
                    break;
                case 6:
                    readMessage();
                    break;
                case 7:
                    deleteMessage();
                    break;
                case 8:
                    clearInbox();
                    break;
                case 9:
                    unregisterUser();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Register new user");
        System.out.println("2. List registered users");
        System.out.println("3. Select active user");
        System.out.println("4. Send message (active user)");
        System.out.println("5. Show active user's inbox");
        System.out.println("6. Read a specific message");
        System.out.println("7. Delete a specific message");
        System.out.println("8. Clear active user's inbox");
        System.out.println("9. Unregister user");
        System.out.println("0. Exit");
    }

    // 1. Register
    private static void registerUser() {
        System.out.print("Enter new username: ");
        String username = scanner.nextLine().trim();
        if (username.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }
        MailClient client = new MailClient(username);
        boolean success = server.registerClient(client);
        if (success && activeUser == null) {
            activeUser = client;
            System.out.println("User '" + username + "' is now the active user.");
        }
    }

    // 2. List users
    private static void listUsers() {
        List<String> users = server.getRegisteredUsernames();
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("Registered users: " + users);
        if (activeUser != null) {
            System.out.println("Active user: " + activeUser.getUsername());
        }
    }

    // 3. Select active user
    private static void selectActiveUser() {
        listUsers();
        if (server.getClientCount() == 0) return;
        System.out.print("Enter username to set as active: ");
        String username = scanner.nextLine().trim();
        if (!server.isValidRecipient(username)) {
            System.out.println("User not found.");
            return;
        }
        activeUser = server.getClient(username);
        System.out.println("Active user set to '" + activeUser.getUsername() + "'.");
    }

    // 4. Send message (active user)
    private static void sendMessage() {
        if (!ensureActiveUser()) return;
        System.out.print("Enter recipient username: ");
        String recipient = scanner.nextLine().trim();
        System.out.print("Enter message body: ");
        String body = scanner.nextLine();
        activeUser.sendMessage(recipient, body);
    }

    // 5. Show inbox
    private static void showInbox() {
        if (!ensureActiveUser()) return;
        activeUser.displayInbox();
    }

    // 6. Read message
    private static void readMessage() {
        if (!ensureActiveUser()) return;
        if (activeUser.isInboxEmpty()) {
            System.out.println("Inbox is empty.");
            return;
        }
        int index = readInt("Enter message index (starting at 1): ") - 1;
        activeUser.displayMessage(index);
    }

    // 7. Delete message
    private static void deleteMessage() {
        if (!ensureActiveUser()) return;
        if (activeUser.isInboxEmpty()) {
            System.out.println("Inbox is empty.");
            return;
        }
        int index = readInt("Enter message index to delete (starting at 1): ") - 1;
        activeUser.deleteMessage(index);
    }

    // 8. Clear inbox
    private static void clearInbox() {
        if (!ensureActiveUser()) return;
        activeUser.clearInbox();
    }

    // 9. Unregister user
    private static void unregisterUser() {
        System.out.print("Enter username to unregister: ");
        String username = scanner.nextLine().trim();
        boolean success = server.unregisterClient(username);
        if (success && activeUser != null && activeUser.getUsername().equals(username)) {
            activeUser = null;
        }
    }

    // Utility
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static boolean ensureActiveUser() {
        if (activeUser == null) {
            System.out.println("No active user selected. Please register or select an active user first.");
            return false;
        }
        return true;
    }

}