# IntelliJ Debugger Guide for Email System

## 🎯 Learning Objectives

This guide will help you master IntelliJ's debugger by practicing on the Email System code.

## 🚀 Getting Started

### 1. Open Project in IntelliJ IDEA
1. Launch IntelliJ IDEA
2. File → Open → Navigate to "SC LAB 05" folder
3. Wait for indexing to complete

### 2. Set Up Debug Configuration
1. Right-click `EmailSystemDemo.java`
2. Select "Run 'EmailSystemDemo.main()'" first to create configuration
3. Then use "Debug 'EmailSystemDemo.main()'" to run in debug mode

## 🔴 Setting Breakpoints

### What is a Breakpoint?
A breakpoint pauses program execution at a specific line, allowing you to inspect the current state.

### How to Set Breakpoints
1. **Click in the left gutter** next to the line number
2. A red circle (🔴) appears when breakpoint is set
3. Click again to remove the breakpoint

### Recommended Practice Breakpoints

#### Exercise 1: Basic Message Flow
Set breakpoints at these locations:

**File: `EmailSystemDemo.java`**
```
Line: alice.sendMessage("bob", "Hello Bob! How are you?");
Why: Start of message sending process
```

**File: `MailClient.java`**
```
Line: MailItem mailItem = new MailItem(this.username, recipientUsername, message);
Why: See message object creation
```

**File: `MailServer.java`**
```
Line: if (!this.isValidRecipient(recipientUsername)) {
Why: Watch recipient validation
```

```
Line: recipient.receiveMessage(mailItem);
Why: See message delivery
```

**File: `MailClient.java`** (in receiveMessage method)
```
Line: this.inbox.add(mailItem);
Why: Watch inbox update
```

## ▶️ Debug Controls

### Main Debug Actions

| Action | Shortcut (Mac) | Purpose |
|--------|----------------|---------|
| **Resume Program** | ⌘ + ⌥ + R | Continue until next breakpoint |
| **Step Over** | F8 | Execute current line, don't enter methods |
| **Step Into** | F7 | Enter into method calls |
| **Step Out** | ⇧ + F8 | Exit current method |
| **Stop** | ⌘ + F2 | Stop debugging |
| **Evaluate Expression** | ⌥ + F8 | Calculate expressions |

### When to Use Each

- **Step Over (F8)**: Most common. Move line by line in current method.
- **Step Into (F7)**: When you want to see what happens inside a method call.
- **Step Out (⇧ + F8)**: When you've seen enough of a method and want to return.

## 🔍 Inspector Windows

### 1. Variables Tab
**Location**: Bottom of debug window

**Shows**: All variables in current scope

**Practice**:
1. Set breakpoint in `MailClient.sendMessage()`
2. Debug the program
3. Inspect variables:
   - `this.username` - The sender's name
   - `recipientUsername` - Who receives the message
   - `message` - The message content

### 2. Watches
**Purpose**: Monitor specific expressions across execution

**How to Add Watch**:
1. Right-click in Variables tab
2. Select "Add to Watches"
3. OR click "+" in Watches tab and type expression

**Practice Watches**:
```
this.inbox.size()
this.registeredClients.size()
mailItem.getSender()
recipientUsername != null
```

### 3. Call Stack
**Location**: Bottom-left of debug window

**Shows**: Sequence of method calls leading to current point

**Practice**:
1. Set breakpoint in `MailClient.receiveMessage()`
2. Debug and examine call stack:
```
receiveMessage:XX, MailClient
routeMessage:XX, MailServer
sendMessage:XX, MailClient
testBasicMessageSending:XX, EmailSystemDemo
main:X, EmailSystemDemo
```

## 📝 Debugging Exercises

### Exercise 1: Trace Message Sending
**Goal**: Follow a message from sender to recipient inbox

**Steps**:
1. Set breakpoints:
   - `MailClient.sendMessage()` - Line: `MailItem mailItem = new MailItem(...)`
   - `MailServer.routeMessage()` - Line: `if (!this.isValidRecipient(...)`
   - `MailClient.receiveMessage()` - Line: `this.inbox.add(mailItem)`

2. Run debugger on `EmailSystemDemo`

3. When it hits first breakpoint:
   - Inspect `this.username` (should be "alice")
   - Inspect `recipientUsername` (should be "bob")
   - Press F8 to execute the line
   - Inspect `mailItem` - expand to see sender, recipient, message

4. Press F7 (Step Into) on `mailServer.routeMessage()`
   - Now you're inside MailServer
   - Inspect `this.registeredClients`
   - See if "bob" is in the map

5. Continue stepping (F8) until you reach `recipient.receiveMessage()`
   - Press F7 to step into this method
   - Watch `mailItem` being added to `inbox`

**Expected Learning**: Understanding the complete flow of message routing

---

### Exercise 2: Inspect Singleton Pattern
**Goal**: Verify that MailServer is truly a singleton

**Steps**:
1. Set breakpoint in `testSingletonPattern()`:
   - Line: `MailServer server2 = MailServer.getInstance();`

2. Run debugger

3. When breakpoint hits:
   - Add watch: `server1`
   - Add watch: `server2`
   - Add watch: `server1 == server2`

4. Step through (F8) the `server3` line

5. Inspect:
   - All three variables point to same object
   - Check object IDs in debugger (they're identical)

**Expected Learning**: How singleton pattern ensures single instance

---

### Exercise 3: Error Handling Investigation
**Goal**: See how errors are caught and handled

**Steps**:
1. Set breakpoints in `testErrorHandlingInvalidRecipient()`:
   - Line: `boolean result = frank.sendMessage("ghost", ...)`

2. Set breakpoint in `MailServer.routeMessage()`:
   - Line: `if (!this.isValidRecipient(recipientUsername)) {`

3. Run debugger

4. When at first breakpoint:
   - Inspect `recipientUsername` (should be "ghost")
   - Press F7 to step into `sendMessage()`
   - Continue stepping until you reach server validation

5. When at server validation breakpoint:
   - Watch `this.registeredClients.keySet()`
   - Step over (F8) the validation
   - Observe: condition is true (invalid recipient)
   - Step over the error message
   - Watch method return `false`

**Expected Learning**: How validation prevents invalid operations

---

### Exercise 4: Collection Inspection
**Goal**: Understand how inbox stores messages

**Steps**:
1. Set breakpoint in `testInboxManagement()`:
   - Line after all three messages sent: `iris.displayInbox()`

2. Run debugger

3. When breakpoint hits:
   - In Variables tab, expand `iris`
   - Expand `inbox` collection
   - You'll see ArrayList with 3 MailItems
   - Expand each MailItem to see its contents

4. Add watches:
   - `iris.inbox.size()`
   - `iris.inbox.get(0).getSender()`
   - `iris.inbox.get(0).getMessage()`

5. Continue debugging through delete operation:
   - Watch size decrease
   - See elements rearrange

**Expected Learning**: How collections store and manage objects

---

## 🎓 Advanced Debugging Techniques

### Conditional Breakpoints
**When**: Only pause if a condition is true

**How to Set**:
1. Right-click the red breakpoint circle
2. Select "Edit Breakpoint" or click once
3. Enter condition: e.g., `recipientUsername.equals("bob")`

**Practice**:
Set conditional breakpoint in `routeMessage()`:
```
Condition: recipientUsername.equals("diana")
```
Now it only pauses for messages to Diana!

---

### Exception Breakpoints
**When**: Pause whenever an exception is thrown

**How to Set**:
1. Run → View Breakpoints (⌘ + ⇧ + F8)
2. Click "+" → Java Exception Breakpoints
3. Enter: `NullPointerException`

**Practice**:
This catches any null pointer errors immediately!

---

### Evaluate Expression
**When**: Calculate values without modifying code

**How to Use**:
1. Pause at a breakpoint
2. Press ⌥ + F8
3. Type expression: `inbox.size() > 0`
4. Click Evaluate

**Practice Expressions**:
```java
this.username.toUpperCase()
this.inbox.isEmpty()
this.registeredClients.containsKey("alice")
mailItem.getSender() + " → " + mailItem.getRecipient()
```

---

## 🐛 Common Debugging Scenarios

### Scenario 1: Message Not Delivered
**Symptom**: Bob's inbox is empty

**Debug Strategy**:
1. Breakpoint at `sendMessage()` - verify it's called
2. Breakpoint at `routeMessage()` - verify it reaches server
3. Check `isValidRecipient()` - is Bob registered?
4. Breakpoint at `receiveMessage()` - is it called?
5. Inspect inbox - is message added?

### Scenario 2: Wrong Sender Name
**Symptom**: Message shows wrong sender

**Debug Strategy**:
1. Breakpoint at `new MailItem(...)` creation
2. Inspect `this.username` - is it correct?
3. Step into constructor
4. Watch `this.sender` assignment
5. Verify MailItem object has correct sender

### Scenario 3: Multiple Recipients Issue
**Symptom**: Message going to wrong person

**Debug Strategy**:
1. Breakpoint at `routeMessage()`
2. Inspect `mailItem.getRecipient()`
3. Breakpoint at `this.registeredClients.get(recipientUsername)`
4. Verify correct MailClient object is retrieved

---

## 📊 Debugging Checklist

When debugging, always check:

- [ ] **Variables**: Are all variables what you expect?
- [ ] **Null Values**: Are any values unexpectedly null?
- [ ] **Collection Sizes**: Do lists/maps have expected number of items?
- [ ] **Object State**: Is object's internal state correct?
- [ ] **Method Parameters**: Are parameters passed correctly?
- [ ] **Return Values**: Does method return expected value?
- [ ] **Conditional Logic**: Do if-statements evaluate as expected?

---

## 💡 Pro Tips

1. **Use "Drop Frame"**: Go back to previous method (right-click in Call Stack)

2. **Mark Object**: Right-click object in Variables → Mark Object → Color-code important objects

3. **Stream Debugger**: When debugging Java Streams, use "Trace Current Stream Chain"

4. **Smart Step Into**: ⇧ + F7 - Choose which method to enter when multiple calls on one line

5. **Run to Cursor**: ⌥ + F9 - Run program until it reaches your cursor position

6. **Show Execution Point**: ⌥ + F10 - Jump back to current execution line if you've scrolled away

---

## 🎯 Practice Challenges

### Challenge 1: Find the Bug
Add this intentionally buggy code and debug it:

```java
// Add to MailClient.java (temporarily)
public void buggyMethod() {
    MailItem item = null;
    String sender = item.getSender(); // NullPointerException!
}
```

**Task**: Use debugger to identify exactly where and why it fails

### Challenge 2: Performance Analysis
**Task**: Count how many times `isValidRecipient()` is called during Test 2

**Hint**: Use breakpoint with "Disable until" option and counter

### Challenge 3: Object Lifecycle
**Task**: Track a single MailItem from creation to inbox storage

**Hint**: 
1. Breakpoint at MailItem constructor
2. Note object ID
3. Watch that specific object through the entire flow

---

## 📚 Additional Resources

### IntelliJ Debugger Shortcuts (Mac)
```
⌘ + ⇧ + F8  → View all breakpoints
⌥ + F8      → Evaluate expression
⌥ + F9      → Run to cursor
F7          → Step into
F8          → Step over
⇧ + F8      → Step out
⌘ + F8      → Toggle breakpoint
```

### Useful Debug Views
- **Memory View**: See all instances of a class
- **Threads View**: Multi-threaded debugging
- **Console**: Standard output and errors

---

## ✅ Learning Verification

After completing this guide, you should be able to:

- [ ] Set and remove breakpoints
- [ ] Use Step Over, Step Into, Step Out
- [ ] Inspect variables and their values
- [ ] Add and monitor watches
- [ ] Read and understand call stack
- [ ] Evaluate expressions during debugging
- [ ] Set conditional breakpoints
- [ ] Trace object lifecycle through code
- [ ] Identify and fix bugs using debugger
- [ ] Understand program flow by stepping through code

---

**Happy Debugging! 🐛➡️✅**

Remember: The debugger is your best friend for understanding code flow and finding issues. Use it liberally!
