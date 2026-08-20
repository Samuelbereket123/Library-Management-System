package services;

import models.Book;
import models.User;
import models.Person;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class Library {
    private Map<Integer, Book> books;
    private Map<Integer, User> users;
    
    public Library() {
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }
    
    public void addBook(int id, String title, String author) {
        if (books.containsKey(id)) {
            System.out.println("Book with ID " + id + " already exists.");
            return;
        }
        Book book = new Book(id, title, author);
        books.put(id, book);
        System.out.println("Book added successfully: " + title);
    }
    
    public void removeBook(int bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Cannot remove book. It is currently borrowed.");
            return;
        }
        books.remove(bookId);
        System.out.println("Book removed successfully.");
    }
    
    public void borrowBook(int userId, int bookId) {
        User user = getOrCreateUser(userId);
        Book book = books.get(bookId);
        
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }
        
        book.setAvailable(false);
        user.addBorrowedBook(book);
        System.out.println("Book borrowed successfully: " + book.getTitle());
    }
    
    public void returnBook(int userId, int bookId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        
        if (!user.getBorrowedBooks().contains(book)) {
            System.out.println("User has not borrowed this book.");
            return;
        }
        
        book.setAvailable(true);
        user.removeBorrowedBook(book);
        System.out.println("Book returned successfully: " + book.getTitle());
    }
    
    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("=== Library Books ===");
        for (Book book : books.values()) {
            book.displayInfo();
        }
    }
    
    public Book getBookById(int bookId) {
        return books.get(bookId);
    }
    
    private User getOrCreateUser(int userId) {
        if (!users.containsKey(userId)) {
            User user = new User("User" + userId, userId);
            users.put(userId, user);
        }
        return users.get(userId);
    }
    
    // ========== FEATURE EXTENSIONS ==========
    
    // User Management Features
    public void registerUser(int id, String name) {
        if (users.containsKey(id)) {
            System.out.println("Error: User with ID " + id + " already exists.");
            return;
        }
        User user = new User(name, id);
        users.put(id, user);
        System.out.println("Success: User '" + name + "' registered with ID " + id);
    }
    
    public void listAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered in the system.");
            return;
        }
        System.out.println("\n=== Registered Users ===");
        for (Person person : users.values()) {
            // Demonstrating polymorphism - calling overridden displayInfo()
            person.displayInfo();
            System.out.println("---");
        }
    }
    
    public void showUserBorrowingHistory(int userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Error: User with ID " + userId + " not found.");
            return;
        }
        System.out.println("\n=== Borrowing History for User ID: " + userId + " ===");
        // Polymorphism demonstration - runtime method resolution
        user.displayInfo();
    }
    
    // Search & Filter Features
    public void searchBookByTitle(String searchTerm) {
        List<Book> results = new ArrayList<>();
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(lowerSearchTerm)) {
                results.add(book);
            }
        }
        
        if (results.isEmpty()) {
            System.out.println("No books found matching '" + searchTerm + "'");
            return;
        }
        
        System.out.println("\n=== Search Results for '" + searchTerm + "' ===");
        System.out.println("Found " + results.size() + " book(s):");
        for (Book book : results) {
            book.displayInfo();
        }
    }
    
    public void searchBookById(int bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Error: No book found with ID " + bookId);
            return;
        }
        System.out.println("\n=== Book Details ===");
        book.displayInfo();
    }
    
    public void listAvailableBooks() {
        List<Book> availableBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }
        
        if (availableBooks.isEmpty()) {
            System.out.println("No books are currently available.");
            return;
        }
        
        System.out.println("\n=== Available Books ===");
        System.out.println("Total available: " + availableBooks.size());
        for (Book book : availableBooks) {
            book.displayInfo();
        }
    }
    
    public void listBorrowedBooks() {
        List<Book> borrowedBooks = new ArrayList<>();
        for (Book book : books.values()) {
            if (!book.isAvailable()) {
                borrowedBooks.add(book);
            }
        }
        
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books are currently borrowed.");
            return;
        }
        
        System.out.println("\n=== Borrowed Books ===");
        System.out.println("Total borrowed: " + borrowedBooks.size());
        for (Book book : borrowedBooks) {
            book.displayInfo();
        }
    }
    
    // Enhanced validation getters
    public boolean userExists(int userId) {
        return users.containsKey(userId);
    }
    
    public boolean bookExists(int bookId) {
        return books.containsKey(bookId);
    }
}
