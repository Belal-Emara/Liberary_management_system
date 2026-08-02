# 📚 Library Management System (LMS)

A simple **console-based Library Management System** developed in **Java** as the **Programming 1 Final Project** for the **Faculty of Computers and Data Science, Alexandria University (2024/2025)**.

The system allows users to manage a collection of books by adding, searching, issuing, returning, editing, deleting, and viewing books while tracking their availability.

---

## 📖 Project Overview

The Library Management System (LMS) is designed to simulate the basic operations of a real library.

The application stores book information using arrays and provides an interactive menu that allows users to perform different library management operations.

Each book contains:

- Book ID (generated automatically)
- Title
- Description
- Availability Status (Available / Issued)

---

## ✨ Features

- ➕ Add a new book
- 🔍 Search books by ID or title
- 📕 Issue (borrow) a book
- 📗 Return a book
- ✏️ Edit book title or description
- ❌ Delete a book
- 📚 View all books
- 🚪 Exit the application

---

## 🛠️ Technologies Used

- Java
- Arrays
- Loops
- Conditional Statements
- Methods
- Scanner Class

---

## 📂 Data Structure

The application stores book information using parallel arrays:

| Array | Purpose |
|--------|----------|
| `bookTitles[]` | Stores book titles |
| `bookDescriptions[]` | Stores book descriptions |
| `bookIssued[]` | Stores book availability (`false = Available`, `true = Issued`) |
| `bookCount` | Tracks the current number of books |

---

## 📋 Menu Options

```
1. Add a Book
2. Search for a Book
3. Issue a Book
4. Return a Book
5. Delete a Book
6. Edit Book Details
7. View All Books
8. Exit
```

---

## 📚 Feature Details

### 1. Add a Book

Adds a new book to the library.

The system:

- Requests the book title.
- Requests the book description.
- Validates that the title is not empty.
- Stores the new book if there is available space.

---

### 2. Search for a Book

Users can search books using:

- Book ID
- Book Title

The system displays:

- Book ID
- Title
- Description
- Availability Status

---

### 3. Issue a Book

Marks a book as borrowed.

The system:

- Requests the Book ID.
- Checks whether the book exists.
- Verifies that the book is available.
- Marks it as **Issued**.

> **Issue** means borrowing a book from the library, making it unavailable until it is returned.

---

### 4. Return a Book

Marks a previously issued book as available again.

The system:

- Requests the Book ID.
- Verifies the book is currently issued.
- Changes its status back to **Available**.

---

### 5. Delete a Book

Removes a book from the library.

The system:

- Requests the Book ID.
- Deletes the selected book.
- Shifts remaining books to maintain continuous indexing.
- Updates the book count.

---

### 6. Edit Book Details

Allows updating a book's information.

Users can edit:

- Title
- Description

The system validates the selected Book ID before updating the information.

---

### 7. View All Books

Displays every book currently stored in the library, including:

- Book ID
- Title
- Description
- Availability Status

---

### 8. Exit

Safely exits the application and closes the `Scanner` object.

---

## ⚠️ Error Handling

The application validates user input to prevent invalid operations.

Examples include:

- Empty book titles.
- Invalid Book IDs.
- Issuing an already issued book.
- Returning a book that is already available.
- Attempting operations on non-existing books.
- Adding books when the library is full.

---

## ▶️ How It Works

1. The user enters the maximum number of books the library can store.
2. The application initializes the required arrays.
3. A menu is displayed continuously.
4. The user selects an operation.
5. The selected operation is performed.
6. The menu appears again until the user chooses **Exit**.

---

## 🖥️ Example Workflow

```
Enter maximum number of books: 5

===== Library Management System =====

1. Add Book
2. Search Book
3. Issue Book
4. Return Book
5. Delete Book
6. Edit Book
7. View All Books
8. Exit

Choose an option: 1

Enter Title:
Clean Code

Enter Description:
A Handbook of Agile Software Craftsmanship

Book added successfully.
```

---

## 🎯 Learning Objectives

This project demonstrates the use of:

- Arrays
- User Input
- Loops
- Conditional Logic
- Modular Programming using Methods
- Basic CRUD Operations
- Input Validation
- Console-Based Menu Systems

