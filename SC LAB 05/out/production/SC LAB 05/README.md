# Java Email System

A comprehensive object-oriented email system demonstrating core Java concepts including Singleton pattern, encapsulation, abstraction, and proper error handling.

## 📋 Project Overview

This email system allows multiple clients to send and receive messages through a centralized mail server. The system demonstrates professional software engineering practices with clean code, proper documentation, and comprehensive testing.

## 🏗️ Architecture

### Core Classes

#### 1. **MailItem**
Represents a single email message with:
- Sender username
- Recipient username
- Message content
- Encapsulated access via getters

#### 2. **MailServer** (Singleton)
Central communication hub that:
- Maintains a single instance using Singleton pattern
- Registers and manages all clients
- Validates recipients before routing messages
- Handles message delivery to inboxes
- Provides error handling for invalid operations

#### 3. **MailClient**
Represents an email user with:
- Unique username
- Personal inbox (ArrayList of MailItems)
- Methods to send and receive messages
- Inbox management capabilities (read, delete, clear)

## 🚀 Features

### Core Functionality
- ✉️ **Send Email** - Clients create and send messages via MailServer
- 📥 **Receive Email** - Server delivers messages to recipient inboxes
- 📖 **Read Messages** - Display individual or all inbox messages
- 🔄 **Multiple Clients** - Support for unlimited simultaneous users

### Error Handling
- ❌ Invalid recipient usernames
- ❌ Empty or null messages
- ❌ Duplicate username registration
- ❌ Invalid inbox operations

### Inbox Management
- View all messages with formatting
- Read specific messages by index
- Delete individual messages
- Clear entire inbox
- Check inbox size and status

## 🎯 Object-Oriented Design Principles

### 1. **Encapsulation**
- All class fields are `private`
- Access controlled through public getter/setter methods
- Internal implementation hidden from users

### 2. **Abstraction**
- Simple, clean interfaces for client interactions
- Complex routing logic hidden in MailServer
- Easy-to-use methods for common operations

### 3. **Singleton Pattern**
- MailServer ensures single instance
- Global access point via `getInstance()`
- Private constructor prevents direct instantiation

### 4. **Proper Use of `this` Keyword**
- All constructors use `this` to reference instance variables
- Clear distinction between parameters and fields

## 📦 File Structure

```
SC LAB 05/
├── MailItem.java           # Email message class
├── MailServer.java         # Singleton server class
├── MailClient.java         # Client user class
├── EmailSystemDemo.java    # Comprehensive test suite
└── README.md              # This file
```

## 🧪 Test Cases

The `EmailSystemDemo.java` includes comprehensive tests:

1. **Basic Message Sending** - Simple A→B communication
2. **Multiple Client Interactions** - Complex multi-user scenarios
3. **Invalid Recipient Handling** - Error case validation
4. **Empty Message Handling** - Input validation testing
5. **Inbox Management** - CRUD operations on inbox
6. **Singleton Pattern Verification** - Architecture validation

## 🔧 Compilation & Execution

### Using Command Line

```bash
# Navigate to project directory
cd "/Users/talha/Downloads/SC LAB 05"

# Compile all Java files
javac *.java

# Run the demonstration
java EmailSystemDemo
```

### Using IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA
2. Right-click on `EmailSystemDemo.java`
3. Select "Run 'EmailSystemDemo.main()'"

## 🐞 Debugging with IntelliJ

### Setting Breakpoints
1. Click in the left gutter next to line numbers
2. Red dot indicates active breakpoint
3. Run in Debug mode (Shift + F9)

### Recommended Breakpoints
- `MailServer.routeMessage()` - Inspect message routing
- `MailClient.sendMessage()` - Track message creation
- `MailClient.receiveMessage()` - View inbox updates
- Test method entry points - Trace test execution

### Debug Features to Use
- **Step Over (F8)** - Execute current line
- **Step Into (F7)** - Enter method calls
- **Variables Tab** - Inspect object states
- **Watches** - Monitor specific expressions
- **Call Stack** - Trace execution flow

## 💡 Usage Examples

### Basic Usage

```java
// Get server instance
MailServer server = MailServer.getInstance();

// Create clients
MailClient alice = new MailClient("alice");
MailClient bob = new MailClient("bob");

// Register with server
server.registerClient(alice);
server.registerClient(bob);

// Send message
alice.sendMessage("bob", "Hello Bob!");

// View inbox
bob.displayInbox();
```

### Error Handling

```java
// Invalid recipient
alice.sendMessage("unknown", "This will fail");
// Output: Error: Recipient 'unknown' not found

// Empty message
alice.sendMessage("bob", "");
// Output: Error: Message cannot be empty
```

### Inbox Management

```java
// Check inbox size
int count = bob.getInboxSize();

// Read specific message
bob.displayMessage(0);

// Delete message
bob.deleteMessage(0);

// Clear all messages
bob.clearInbox();
```

## 📊 Expected Output

When running `EmailSystemDemo`, you'll see:

```
==============================================
   JAVA EMAIL SYSTEM - DEMONSTRATION
==============================================

>>> TEST 1: Basic Message Sending
-------------------------------------------
Client 'alice' registered successfully
Client 'bob' registered successfully
Message delivered from 'alice' to 'bob'

========================================
Inbox for: bob
========================================
Total messages: 1
----------------------------------------

Message #1
From: alice
To: bob
Message: Hello Bob! How are you?
----------------------------------------

✓ Test 1 Passed: Basic message sending works correctly
...
```

## 🎓 Learning Objectives

This project demonstrates:

- ✅ Object-Oriented Programming principles
- ✅ Design patterns (Singleton)
- ✅ Encapsulation and data hiding
- ✅ Error handling and validation
- ✅ Collection framework usage (ArrayList, HashMap)
- ✅ Clean code and documentation practices
- ✅ Comprehensive testing strategies
- ✅ Debugging techniques

## 🔍 Code Quality Features

- **Comprehensive Comments** - JavaDoc style documentation
- **Descriptive Names** - Clear, self-documenting identifiers
- **Error Messages** - Helpful feedback for all error cases
- **Consistent Formatting** - Professional code style
- **Modular Design** - Single responsibility principle
- **Defensive Programming** - Null checks and validation

## 📝 Future Enhancements

Possible extensions:
- Message timestamps
- Message priorities
- Read/unread status
- Message search functionality
- Spam filtering
- Group messaging
- Message attachments
- Persistent storage (file/database)

## 👨‍💻 Author

Created for SC Lab 05 - Object-Oriented Programming demonstration

---

**Note**: This is an educational project demonstrating OOP concepts and best practices in Java development.
