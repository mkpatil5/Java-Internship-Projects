import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Book {
    private static int nextId = 1;
    private final int id;
    private String title;
    private String author;

    public Book(String title, String author) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: \"" + title + "\" | Author: " + author;
    }
}

public class LibraryManagementSystem {

    private static final List<Book> library = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Basic Library Management System ===");

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayAllBooks();
                    break;
                case 3:
                    searchByTitle();
                    break;
                case 4:
                    removeBookById();
                    break;
                case 5:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }

        } while (choice != 5);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Add New Book");
        System.out.println("2. Display All Books");
        System.out.println("3. Search Book by Title");
        System.out.println("4. Remove Book by ID");
        System.out.println("5. Exit");
    }

    private static void addBook() {
        System.out.print("Enter book title: ");
        String title = sc.nextLine().trim();
        System.out.print("Enter author name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty.");
            return;
        }

        Book book = new Book(title, author);
        library.add(book);
        System.out.println("Book added successfully: " + book);
    }

    private static void displayAllBooks() {
        if (library.isEmpty()) {
            System.out.println("Library is empty.");
            return;
        }
        System.out.println("\nAll books in library:");
        for (Book b : library) {
            System.out.println(b);
        }
    }

    private static void searchByTitle() {
        System.out.print("Enter title or partial title to search: ");
        String query = sc.nextLine().trim().toLowerCase();
        if (query.isEmpty()) {
            System.out.println("Search query cannot be empty.");
            return;
        }

        List<Book> results = new ArrayList<>();
        for (Book b : library) {
            if (b.getTitle().toLowerCase().contains(query)) {
                results.add(b);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No books found matching: " + query);
        } else {
            System.out.println("Search results:");
            for (Book b : results) {
                System.out.println(b);
            }
        }
    }

    private static void removeBookById() {
        int id = readInt("Enter book ID to remove: ");
        Iterator<Book> it = library.iterator();
        boolean removed = false;
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getId() == id) {
                it.remove();
                System.out.println("Removed book: " + b);
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("No book found with ID: " + id);
        }
    }

    // Helper to safely read integer (and consume newline)
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

