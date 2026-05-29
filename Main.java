import services.Library;
import utils.InputHelper;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        InputHelper input = new InputHelper();
        
        while (true) {
            displayMenu();
            int choice = input.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    handleAddBook(library, input);
                    break;
                case 2:
                    handleRemoveBook(library, input);
                    break;
                case 3:
                    handleBorrowBook(library, input);
                    break;
                case 4:
                    handleReturnBook(library, input);
                    break;
                case 5:
                    library.listBooks();
                    break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }
    
    private static void displayMenu() {
        System.out.println("=== Library Management System ===");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Borrow Book");
        System.out.println("4. Return Book");
        System.out.println("5. List All Books");
        System.out.println("6. Exit");
    }
    
    private static void handleAddBook(Library library, InputHelper input) {
        int id = input.getInt("Enter book ID: ");
        String title = input.getString("Enter book title: ");
        String author = input.getString("Enter book author: ");
        library.addBook(id, title, author);
    }
    
    private static void handleRemoveBook(Library library, InputHelper input) {
        int id = input.getInt("Enter book ID to remove: ");
        library.removeBook(id);
    }
    
    private static void handleBorrowBook(Library library, InputHelper input) {
        int userId = input.getInt("Enter user ID: ");
        int bookId = input.getInt("Enter book ID: ");
        library.borrowBook(userId, bookId);
    }
    
    private static void handleReturnBook(Library library, InputHelper input) {
        int userId = input.getInt("Enter user ID: ");
        int bookId = input.getInt("Enter book ID: ");
        library.returnBook(userId, bookId);
    }
}
