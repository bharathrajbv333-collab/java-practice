import java.util.ArrayList;
import java.util.Scanner;

// Abstraction using an Interface
interface LibraryOperations {
    void addBook(Book book);
    void borrowBook(int bookId, User user);
    void returnBook(int bookId, User user);
    void displayBooks();
}

// Encapsulation: Book class with private fields
class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void displayBook() {
        System.out.printf("ID: %-4d | Title: %-25s | Author: %-18s | Status: %s%n",
                bookId, title, author, (isAvailable ? "Available" : "Borrowed"));
    }
}

// Abstraction & Encapsulation: Abstract User base class
abstract class User {
    private int userId;
    private String name;
    private int borrowedCount;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedCount = 0;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public void incrementBorrowed() {
        borrowedCount++;
    }

    public void decrementBorrowed() {
        if (borrowedCount > 0) borrowedCount--;
    }

    // Abstract method implemented differently by subclasses
    public abstract int getMaxBorrowLimit();
    public abstract String getUserRole();
}

// Inheritance: StudentUser
class StudentUser extends User {
    public StudentUser(int userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBorrowLimit() {
        return 3;
    }

    @Override
    public String getUserRole() {
        return "Student";
    }
}

// Inheritance: FacultyUser
class FacultyUser extends User {
    public FacultyUser(int userId, String name) {
        super(userId, name);
    }

    @Override
    public int getMaxBorrowLimit() {
        return 5;
    }

    @Override
    public String getUserRole() {
        return "Faculty";
    }
}

// Library class implementing LibraryOperations
class Library implements LibraryOperations {
    private ArrayList<Book> books = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    private Book findBookById(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    @Override
    public void borrowBook(int bookId, User user) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book ID " + bookId + " not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Sorry, '" + book.getTitle() + "' is already borrowed.");
            return;
        }
        if (user.getBorrowedCount() >= user.getMaxBorrowLimit()) {
            System.out.println(user.getName() + " (" + user.getUserRole()
                    + ") has reached the borrow limit of " + user.getMaxBorrowLimit() + " books.");
            return;
        }

        book.setAvailable(false);
        user.incrementBorrowed();
        System.out.println(user.getName() + " successfully borrowed '" + book.getTitle() + "'.");
    }

    @Override
    public void returnBook(int bookId, User user) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book ID " + bookId + " not found.");
            return;
        }
        if (book.isAvailable()) {
            System.out.println("This book is already in the library.");
            return;
        }

        book.setAvailable(true);
        user.decrementBorrowed();
        System.out.println(user.getName() + " returned '" + book.getTitle() + "'.");
    }

    @Override
    public void displayBooks() {
        System.out.println("\n--- Library Catalog ---");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) {
            b.displayBook();
        }
        System.out.println("-----------------------");
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Seed sample books
        library.addBook(new Book(1, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(2, "Head First Java", "Kathy Sierra"));
        library.addBook(new Book(3, "Effective Java", "Joshua Bloch"));

        // Sample user (Polymorphism: User reference)
        User currentUser = new StudentUser(201, "Bharath");

        int choice;
        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("Logged in as: " + currentUser.getName() + " (" + currentUser.getUserRole()
                    + " | Borrowed: " + currentUser.getBorrowedCount() + "/" + currentUser.getMaxBorrowLimit() + ")");
            System.out.println("1. View All Books");
            System.out.println("2. Add a Book");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.displayBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    int borrowId = sc.nextInt();
                    library.borrowBook(borrowId, currentUser);
                    break;
                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId, currentUser);
                    break;
                case 5:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
