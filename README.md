# Library Management System - OOP Demonstration

A comprehensive Java-based Library Management System demonstrating core Object-Oriented Programming principles including **Encapsulation**, **Inheritance**, and **Polymorphism**.

## 📋 Project Overview

This system is built as an educational MVP to showcase clean OOP architecture and design patterns. It provides a complete library management solution with user-friendly features and robust error handling.

## 🏗️ Architecture

```
Library-Management-System/
├── Main.java                    # Entry point with menu-driven interface
├── models/
│   ├── Person.java             # Base class demonstrating inheritance
│   ├── User.java               # Extends Person, demonstrates polymorphism
│   └── Book.java               # Book entity with encapsulation
├── services/
│   └── Library.java            # Core business logic and operations
└── utils/
    └── InputHelper.java        # Safe input handling utility
```

## 🎯 OOP Principles Demonstrated

### 1. **Encapsulation**
- All model classes use private fields with public getters/setters
- Data hiding and controlled access to object state
- Example: `Book` class with private `id`, `title`, `author`, `isAvailable`

### 2. **Inheritance**
- `User` extends `Person` base class
- Inherits common attributes (`name`, `id`) and methods
- Adds specialized behavior (borrowed books management)

### 3. **Polymorphism**
- `User` overrides `displayInfo()` method from `Person`
- Runtime method resolution demonstrates dynamic polymorphism
- See "Polymorphism Demonstration" feature in menu (Option 13)

## ✨ Features

### Book Management
- ✅ Add new books to the library
- ✅ Remove books (with borrowed status validation)
- ✅ List all books with availability status
- ✅ Duplicate book ID prevention

### User Management
- ✅ Register new users with custom names
- ✅ List all registered users
- ✅ View user borrowing history
- ✅ Automatic user creation on first borrow

### Borrow/Return System
- ✅ Borrow books with availability checking
- ✅ Return books with validation
- ✅ Prevent borrowing already borrowed books
- ✅ Prevent returning books not borrowed by user
- ✅ Track borrowed books per user

### Search & Filter
- ✅ Search books by title (partial match supported)
- ✅ Search books by ID
- ✅ Filter available books only
- ✅ Filter borrowed books only

### User Experience
- ✅ Formatted console output with clear sections
- ✅ Input validation (non-empty strings, positive numbers)
- ✅ User-friendly error messages
- ✅ Comprehensive menu system
- ✅ Pause between operations for readability

## 🚀 How to Run

### Compilation
```bash
javac Main.java
```

### Execution
```bash
java Main
```

## 📖 Usage Example

```
╔════════════════════════════════════════════╗
║   LIBRARY MANAGEMENT SYSTEM - ENHANCED    ║
║        OOP Principles Demonstration       ║
╚════════════════════════════════════════════╝

┌─────────────────────────────────────────┐
│          MAIN MENU                      │
├─────────────────────────────────────────┤
│  BOOK MANAGEMENT                        │
│    1. Add Book                          │
│    2. Remove Book                       │
│    3. Borrow Book                       │
│    4. Return Book                       │
│    5. List All Books                    │
│                                         │
│  USER MANAGEMENT                        │
│    6. Register New User                 │
│    7. List All Users                    │
│    8. Show User Borrowing History       │
│                                         │
│  SEARCH & FILTER                        │
│    9. Search Book by Title              │
│   10. Search Book by ID                 │
│   11. List Available Books              │
│   12. List Borrowed Books               │
│                                         │
│  DEMO                                   │
│   13. Polymorphism Demonstration        │
│                                         │
│    0. Exit System                       │
└─────────────────────────────────────────┘
```

## 🔍 Key Implementation Details

### Edge Case Handling
- Empty library checks
- Invalid book/user ID handling
- Duplicate entry prevention
- Borrowed book removal prevention
- Invalid return attempt prevention

### Input Validation
- Non-empty string validation
- Positive number validation
- Number format exception handling
- Clear error messages for invalid input

### Code Quality
- Clean separation of concerns
- No business logic in Main.java
- Modular and maintainable code
- Consistent naming conventions
- Comprehensive comments

## 🎓 Educational Value

This project is ideal for:
- Learning OOP fundamentals in Java
- Understanding inheritance and polymorphism
- Practicing clean code architecture
- Implementing CRUD operations
- Building console-based applications

## 🛠️ Technology Stack

- **Language**: Java
- **Paradigm**: Object-Oriented Programming
- **Architecture**: Layered (Models, Services, Utils)
- **Interface**: Console-based menu system

## 📝 Future Extension Ideas

This MVP provides a solid foundation for:
- File-based persistence (save/load data)
- Database integration
- Due date tracking and late fees
- Book categories and genres
- Advanced search with multiple filters
- User authentication system
- GUI implementation

## 👥 Development Team

- **Core System**: Foundation architecture and OOP models
- **Feature Extensions**: Search, filters, enhanced UX, and user management

## 📄 License

This project is created for educational purposes.

---

**Note**: This is an MVP (Minimum Viable Product) designed to demonstrate OOP principles. It uses in-memory storage and does not persist data between sessions.
