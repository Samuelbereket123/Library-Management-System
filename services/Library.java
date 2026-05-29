package services;

import models.Book;
import models.User;
import java.util.HashMap;
import java.util.Map;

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
}
