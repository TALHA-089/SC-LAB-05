# Email System Architecture

## Class Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        MailServer                           │
│                       (Singleton)                           │
├─────────────────────────────────────────────────────────────┤
│ - instance: MailServer (static)                             │
│ - registeredClients: Map<String, MailClient>                │
├─────────────────────────────────────────────────────────────┤
│ - MailServer()                                              │
│ + getInstance(): MailServer                                 │
│ + registerClient(MailClient): boolean                       │
│ + unregisterClient(String): boolean                         │
│ + isValidRecipient(String): boolean                         │
│ + routeMessage(MailItem): boolean                           │
│ + getRegisteredUsernames(): List<String>                    │
│ + getClientCount(): int                                     │
└─────────────────────────────────────────────────────────────┘
                              ▲
                              │ uses
                              │
┌─────────────────────────────┴───────────────────────────────┐
│                        MailClient                           │
├─────────────────────────────────────────────────────────────┤
│ - username: String                                          │
│ - inbox: List<MailItem>                                     │
│ - mailServer: MailServer                                    │
├─────────────────────────────────────────────────────────────┤
│ + MailClient(String)                                        │
│ + getUsername(): String                                     │
│ + sendMessage(String, String): boolean                      │
│ + receiveMessage(MailItem): void                            │
│ + getInboxSize(): int                                       │
│ + isInboxEmpty(): boolean                                   │
│ + getMessage(int): MailItem                                 │
│ + getAllMessages(): List<MailItem>                          │
│ + displayInbox(): void                                      │
│ + displayMessage(int): void                                 │
│ + clearInbox(): void                                        │
│ + deleteMessage(int): boolean                               │
└─────────────────────────────────────────────────────────────┘
                              │ contains
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                         MailItem                            │
├─────────────────────────────────────────────────────────────┤
│ - sender: String                                            │
│ - recipient: String                                         │
│ - message: String                                           │
├─────────────────────────────────────────────────────────────┤
│ + MailItem(String, String, String)                          │
│ + getSender(): String                                       │
│ + getRecipient(): String                                    │
│ + getMessage(): String                                      │
│ + toString(): String                                        │
└─────────────────────────────────────────────────────────────┘
```

## System Flow

### Message Sending Flow

```
┌──────────┐                                    ┌──────────┐
│  Alice   │                                    │   Bob    │
│ (Client) │                                    │ (Client) │
└────┬─────┘                                    └────▲─────┘
     │                                               │
     │ 1. sendMessage("bob", "Hello")               │
     ▼                                               │
┌─────────────────┐                                 │
│   Create        │                                 │
│   MailItem      │                                 │
│ sender: alice   │                                 │
│ recipient: bob  │                                 │
│ message: Hello  │                                 │
└────┬────────────┘                                 │
     │                                               │
     │ 2. routeMessage(mailItem)                    │
     ▼                                               │
┌──────────────────────────────────┐                │
│       MailServer                 │                │
│   (Singleton Instance)           │                │
├──────────────────────────────────┤                │
│ 3. Validate recipient exists     │                │
│ 4. Validate message not empty    │                │
│ 5. Look up Bob's MailClient      │                │
│ 6. Call bob.receiveMessage()     │─────────────── │
└──────────────────────────────────┘                │
                                                     │
                                                     │ 7. Add to inbox
                                                     │
                                                     ▼
                                              ┌──────────────┐
                                              │ Bob's Inbox  │
                                              │ [MailItem]   │
                                              └──────────────┘
```

## Object Relationships

### Singleton Pattern (MailServer)

```
┌──────────────┐       ┌──────────────┐       ┌──────────────┐
│   Client A   │       │   Client B   │       │   Client C   │
└──────┬───────┘       └──────┬───────┘       └──────┬───────┘
       │                      │                       │
       │ getInstance()        │ getInstance()         │ getInstance()
       ▼                      ▼                       ▼
       └──────────────────────┴───────────────────────┘
                              │
                              ▼
                    ┌──────────────────┐
                    │   MailServer     │
                    │ (Single Instance)│
                    └──────────────────┘
```

### Client-Server Registration

```
┌──────────────────────────────────────────┐
│            MailServer                    │
│  registeredClients HashMap:              │
│  ┌────────────────────────────────────┐  │
│  │ "alice"  ───►  MailClient(alice)   │  │
│  │ "bob"    ───►  MailClient(bob)     │  │
│  │ "charlie"───►  MailClient(charlie) │  │
│  │ "diana"  ───►  MailClient(diana)   │  │
│  └────────────────────────────────────┘  │
└──────────────────────────────────────────┘
```

### Client Inbox Structure

```
┌──────────────────────────────────────────┐
│       MailClient (alice)                 │
│  inbox ArrayList:                        │
│  ┌────────────────────────────────────┐  │
│  │ [0] MailItem (from: bob)           │  │
│  │ [1] MailItem (from: charlie)       │  │
│  │ [2] MailItem (from: diana)         │  │
│  │ [3] MailItem (from: bob)           │  │
│  └────────────────────────────────────┘  │
└──────────────────────────────────────────┘
```

## Design Patterns Used

### 1. Singleton Pattern
**Class**: `MailServer`

**Purpose**: Ensure only one mail server instance exists

**Implementation**:
- Private constructor
- Static instance variable
- Public static `getInstance()` method

### 2. Encapsulation
**All Classes**: `MailItem`, `MailServer`, `MailClient`

**Purpose**: Hide internal implementation details

**Implementation**:
- Private fields
- Public getter/setter methods
- Controlled access to data

### 3. Dependency Injection
**Class**: `MailClient`

**Purpose**: MailClient receives MailServer reference

**Implementation**:
```java
public MailClient(String username) {
    this.username = username;
    this.mailServer = MailServer.getInstance();
}
```

## Error Handling Strategy

```
┌─────────────────────────────────────────────────────────┐
│                  Error Scenarios                        │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  1. Invalid Recipient                                   │
│     ├─ Check: isValidRecipient()                        │
│     └─ Action: Return false, print error message        │
│                                                         │
│  2. Empty Message                                       │
│     ├─ Check: message == null || message.trim().isEmpty()│
│     └─ Action: Return false, print error message        │
│                                                         │
│  3. Duplicate Username                                  │
│     ├─ Check: registeredClients.containsKey()           │
│     └─ Action: Return false, print error message        │
│                                                         │
│  4. Null MailItem                                       │
│     ├─ Check: mailItem == null                          │
│     └─ Action: Return false, print error message        │
│                                                         │
│  5. Invalid Inbox Index                                 │
│     ├─ Check: index < 0 || index >= inbox.size()        │
│     └─ Action: Return null/false, print error message   │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

## Method Call Sequence

### Complete Message Send Scenario

```
1. alice.sendMessage("bob", "Hello")
   │
   ├── Validate recipientUsername not null/empty
   ├── Validate message not null/empty
   │
   ├── Create: new MailItem("alice", "bob", "Hello")
   │
   └── Call: mailServer.routeMessage(mailItem)
       │
       ├── Validate mailItem not null
       ├── Validate message not null/empty
       │
       ├── Call: isValidRecipient("bob")
       │   └── Check: registeredClients.containsKey("bob")
       │
       ├── Get: recipient = registeredClients.get("bob")
       │
       └── Call: recipient.receiveMessage(mailItem)
           │
           └── inbox.add(mailItem)
```

## Data Structures

### MailServer
- **HashMap<String, MailClient>**: O(1) lookup for clients by username

### MailClient
- **ArrayList<MailItem>**: Sequential storage for inbox messages

## Key OOP Principles Demonstrated

### 1. **Encapsulation**
- All data is private
- Access through controlled methods

### 2. **Abstraction**
- Complex routing hidden behind simple interfaces
- Users don't need to know internal workings

### 3. **Single Responsibility**
- MailItem: Represents message data
- MailServer: Manages routing and clients
- MailClient: Manages user actions and inbox

### 4. **Composition**
- MailClient HAS-A inbox (List of MailItem)
- MailServer HAS-A collection of MailClient

### 5. **Information Hiding**
- Private constructors (Singleton)
- Private fields with public accessors
- Implementation details hidden from users
