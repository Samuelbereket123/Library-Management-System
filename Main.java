import services.Library;
import utils.InputHelper;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        InputHelper input = new InputHelper();
        
        printWelcomeBanner();
        
        while (true) {
            displayMenu();
            int choice = input.getInt("\nEnter your choice: ");
            System.out.println();
            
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
                    handleRegisterUser(library, input);
                    break;
                case 7:
                    library.listAllUsers();
                    break;
                case 8:
                    handleShowUserHistory(library, input);
                    break;
                case 9:
                    handleSearchByTitle(library, input);
                    break;
                case 10:
                    handleSearchById(library, input);
                    break;
                case 11:
                    library.listAvailableBooks();
                    break;
                case 12:
                    library.listBorrowedBooks();
                    break;
                case 13:
                    handlePolymorphismDemo(library);
                    break;
                case 0:
                    printExitMessage();
                    input.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice. Please select a number from the menu.");
            }
            
            pauseForUser(input);
        }
    }
    
    private static void printWelcomeBanner() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM - ENHANCED    ║");
        System.out.println("║        OOP Principles Demonstration       ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static void displayMenu() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│          MAIN MENU                      │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│  BOOK MANAGEMENT                        │");
        System.out.println("│    1. Add Book                          │");
        System.out.println("│    2. Remove Book                       │");
        System.out.println("│    3. Borrow Book                       │");
        System.out.println("│    4. Return Book                       │");
        System.out.println("│    5. List All Books                    │");
        System.out.println("│                                         │");
        System.out.println("│  USER MANAGEMENT                        │");
        System.out.println("│    6. Register New User                 │");
        System.out.println("│    7. List All Users                    │");
        System.out.println("│    8. Show User Borrowing History       │");
        System.out.println("│                                         │");
        System.out.println("│  SEARCH & FILTER                        │");
        System.out.println("│    9. Search Book by Title              │");
        System.out.println("│   10. Search Book by ID                 │");
        System.out.println("│   11. List Available Books              │");
        System.out.println("│   12. List Borrowed Books               │");
        System.out.println("│                                         │");
        System.out.println("│  DEMO                                   │");
        System.out.println("│   13. Polymorphism Demonstration        │");
        System.out.println("│                                         │");
        System.out.println("│    0. Exit System                       │");
        System.out.println("└─────────────────────────────────────────┘");
    }
    
    private static void handleAddBook(Library library, InputHelper input) {
        System.out.println(">>> ADD NEW BOOK <<<");
        int id = input.getPositiveInt("Enter book ID: ");
        String title = input.getNonEmptyString("Enter book title: ");
        String author = input.getNonEmptyString("Enter book author: ");
        library.addBook(id, title, author);
    }
    
    private static void handleRemoveBook(Library library, InputHelper input) {
        System.out.println(">>> REMOVE BOOK <<<");
        int id = input.getPositiveInt("Enter book ID to remove: ");
        library.removeBook(id);
    }
    
    private static void handleBorrowBook(Library library, InputHelper input) {
        System.out.println(">>> BORROW BOOK <<<");
        int userId = input.getPositiveInt("Enter user ID: ");
        int bookId = input.getPositiveInt("Enter book ID: ");
        library.borrowBook(userId, bookId);
    }
    
    private static void handleReturnBook(Library library, InputHelper input) {
        System.out.println(">>> RETURN BOOK <<<");
        int userId = input.getPositiveInt("Enter user ID: ");
        int bookId = input.getPositiveInt("Enter book ID: ");
        library.returnBook(userId, bookId);
    }
    
    private static void handleRegisterUser(Library library, InputHelper input) {
        System.out.println(">>> REGISTER NEW USER <<<");
        int id = input.getPositiveInt("Enter user ID: ");
        String name = input.getNonEmptyString("Enter user name: ");
        library.registerUser(id, name);
    }
    
    private static void handleShowUserHistory(Library library, InputHelper input) {
        System.out.println(">>> USER BORROWING HISTORY <<<");
        int userId = input.getPositiveInt("Enter user ID: ");
        library.showUserBorrowingHistory(userId);
    }
    
    private static void handleSearchByTitle(Library library, InputHelper input) {
        System.out.println(">>> SEARCH BOOK BY TITLE <<<");
        String searchTerm = input.getNonEmptyString("Enter book title (partial match allowed): ");
        library.searchBookByTitle(searchTerm);
    }
    
    private static void handleSearchById(Library library, InputHelper input) {
        System.out.println(">>> SEARCH BOOK BY ID <<<");
        int bookId = input.getPositiveInt("Enter book ID: ");
        library.searchBookById(bookId);
    }
    
    private static void handlePolymorphismDemo(Library library) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║     POLYMORPHISM DEMONSTRATION            ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("\nThis demonstrates runtime polymorphism:");
        System.out.println("- Person reference calling overridden displayInfo()");
        System.out.println("- User class extends Person and overrides displayInfo()");
        System.out.println("- At runtime, the correct version is called\n");
        
        library.listAllUsers();
        
        System.out.println("\n✓ Notice how User's displayInfo() shows borrowed books");
        System.out.println("✓ This is polymorphism in action!");
    }
    
    private static void printExitMessage() {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   Thank you for using the Library System  ║");
        System.out.println("║              Goodbye!                      ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
    
    private static void pauseForUser(InputHelper input) {
        System.out.println("\nPress Enter to continue...");
        input.getString("");
    }
}
