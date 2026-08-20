package models;

import java.util.ArrayList;
import java.util.List;

public class User extends Person {
    private List<Book> borrowedBooks;
    
    public User(String name, int id) {
        super(name, id);
        this.borrowedBooks = new ArrayList<>();
    }
    
    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    
    public void addBorrowedBook(Book book) {
        borrowedBooks.add(book);
    }
    
    public void removeBorrowedBook(Book book) {
        borrowedBooks.remove(book);
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Borrowed Books: " + borrowedBooks.size());
        for (Book book : borrowedBooks) {
            System.out.println("  - " + book.getTitle());
        }
    }
}
