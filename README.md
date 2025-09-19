# 📚 LibraNet – Online Library Management System
## 📖 Overview
LibraNet is an object-oriented library management system implemented in Java. It manages different types of library items such as Books, Audiobooks, and E-Magazines, providing common operations like borrowing, returning, checking availability, and searching, while also supporting specialized behaviors like playing audiobooks or archiving e-magazines.

This project demonstrates:

✅ Clean, reusable design (using inheritance, interfaces, and abstraction)

✅ Extensibility for future growth (easy to add more item types)

✅ Strong error handling and data management (invalid input checks, exceptions, etc.)

✅ Interactive console-based menu for user operations

## 🏗️ Project Structure
```java title="Java"
LibraNetTest.java   // main file containing all classes and test menu
```
### 🔹 Interfaces

Borrowable → Defines operations like borrowItem(), returnItem(), and calculateFine().

Playable → Defines play() for audiobooks.

### 🔹 Abstract Class

LibraryItem → Base class for all items. Contains:

itemId, title, author, available, borrowedDays

Implements Borrowable interface

Provides common logic for borrowing, returning, and fine calculation

### 🔹 Concrete Classes

Book

Extra field: pageCount

Method: getPageCount()

Audiobook (implements Playable)

Extra field: duration (minutes)

Method: play()

EMagazine

Extra field: issueNumber

Method: archiveIssue()

### 🔹 LibrarySystem Manager

Handles the collection of items (using HashMap):

addItem() → Add new items

borrowItem() → Borrow with string duration parsing

returnItem() → Return items and calculate fine

searchItemByTitle() → Case-insensitive search

showAllItems() → Display all items

getItem() → Fetch item by ID for specialized behavior

### 🔹 Main Class (LibraNetTest)

Provides an interactive console menu using Scanner. Users can:

Borrow Item

Return Item

Search by Title

Play Audiobook

Archive E-Magazine

Show All Items

Exit

## 🖥️ How to Run
Save the file as LibraNetTest.java

Compile:
```bash title="Bash"
javac LibraNetTest.java
```
Run:
```bash title="Bash"
java LibraNetTest
```

## 🎮 Example Run
```mathematica title="Mathematica"
===== LibraNet Menu =====
1. Borrow Item
2. Return Item
3. Search Item by Title
4. Play Audiobook
5. Archive E-Magazine
6. Show All Items
0. Exit
Enter your choice: 1
Enter Item ID: 1
Enter duration in days: 5
Java Basics borrowed for 5 days.

===== LibraNet Menu =====
Enter your choice: 2
Enter Item ID: 1
Enter overdue days: 2
Java Basics returned.
Fine for overdue: Rs 20.0
```

## 🔒 Error Handling
Entering non-numeric borrowing duration → "Invalid duration format. Enter numbers only."

Borrowing an already borrowed item → "Error: Item already borrowed."

Returning an invalid item ID → "Error: Item ID not found."

Prevents invalid menu inputs with checks

## 🌟 Extensibility
Adding a new type of library item is easy:

Extend LibraryItem

Implement/override showDetails()

Add specialized behaviors if needed

Example: Add a ResearchPaper class with getCitations()

## 🏆 Why This Design?
Inheritance: Common logic (borrow, return, fine) is reused in LibraryItem.

Interfaces: Specialized behavior (Playable, Borrowable) is enforced cleanly.

Polymorphism: Works with LibraryItem references for any type (Book, Audiobook, EMagazine).

Encapsulation: Data like available and borrowedDays is private with controlled access.

Robustness: Error handling ensures invalid inputs don’t crash the program.

## 📌 Sample Items Preloaded

Book(1, "Java Basics", "John Doe", 350)

Audiobook(2, "Learn Java", "Jane Smith", 120)

EMagazine(3, "Tech Today", "Editor X", 45)

## ✅ Deliverables Covered

Specialized Behaviors: ✔️

Data Handling & Error Handling: ✔️

Reusable, Extensible Design: ✔️

Interactive Testing: ✔️

## 🔮 Future Enhancements

Persistent storage (save items to file/DB)

GUI version (JavaFX / Swing)

User accounts & authentication

Fine payment tracking


📌 Author: Suvansh Choudhary
📌 Project: iLEAD 2026 Challenge – LibraNet