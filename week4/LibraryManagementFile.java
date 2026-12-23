import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class BookItem {
    private int id;
    private String title;
    private String author;
    private boolean available;

    public BookItem(int id, String title, String author, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String toFileLine() {
        return id + "|" + title + "|" + author + "|" + available;
    }

    public static BookItem fromFileLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 4) return null;
        return new BookItem(
                Integer.parseInt(parts[0].trim()),
                parts[1].trim(),
                parts[2].trim(),
                Boolean.parseBoolean(parts[3].trim())
        );
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Title: %-25s | Author: %-18s | Status: %s",
                id, title, author, (available ? "Available" : "Issued"));
    }
}

class FileLibrary {
    private static final String FILE_NAME = "library_books.txt";
    private ArrayList<BookItem> books = new ArrayList<>();

    public FileLibrary() {
        loadBooks();
        if (books.isEmpty()) {
            books.add(new BookItem(1, "Clean Code", "Robert C. Martin", true));
            books.add(new BookItem(2, "Effective Java", "Joshua Bloch", true));
            saveBooks();
        }
    }

    public void addBook(int id, String title, String author) {
        for (BookItem b : books) {
            if (b.getId() == id) {
                System.out.println("Book ID " + id + " already exists.");
                return;
            }
        }
        books.add(new BookItem(id, title, author, true));
        saveBooks();
        System.out.println("Book added and saved to " + FILE_NAME);
    }

    public void issueBook(int id) {
        BookItem b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (!b.isAvailable()) {
            System.out.println("Book is already issued.");
        } else {
            b.setAvailable(false);
            saveBooks();
            System.out.println("Book issued: " + b.getTitle());
        }
    }

    public void returnBook(int id) {
        BookItem b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (b.isAvailable()) {
            System.out.println("Book is already in the library.");
        } else {
            b.setAvailable(true);
            saveBooks();
            System.out.println("Book returned: " + b.getTitle());
        }
    }

    public void viewBooks() {
        System.out.println("\n--- Library Catalog ---");
        for (BookItem b : books) {
            System.out.println(b);
        }
        System.out.println("-----------------------");
    }

    private BookItem findBook(int id) {
        for (BookItem b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private void saveBooks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BookItem b : books) {
                bw.write(b.toFileLine());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    private void loadBooks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    BookItem item = BookItem.fromFileLine(line);
                    if (item != null) books.add(item);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }
}

public class LibraryManagementFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileLibrary library = new FileLibrary();
        int choice = 0;

        do {
            System.out.println("\n=== Library Management System (OOP + File I/O) ===");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        library.viewBooks();
                        break;
                    case 2:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        library.addBook(id, title, author);
                        break;
                    case 3:
                        System.out.print("Enter Book ID to issue: ");
                        library.issueBook(sc.nextInt());
                        break;
                    case 4:
                        System.out.print("Enter Book ID to return: ");
                        library.returnBook(sc.nextInt());
                        break;
                    case 5:
                        System.out.println("Exiting... All changes are saved.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }
        } while (choice != 5);

        sc.close();
    }
}
