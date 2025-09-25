package Library;
import java.util.*;
import java.time.LocalDate;

class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;
    private LocalDate issueDate;   
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issueDate = null;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public LocalDate getIssueDate() { return issueDate; }

    public void setIssued(boolean issued, LocalDate date) {
        this.isIssued = issued;
        this.issueDate = issued ? date : null;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " +
               (isIssued ? "Issued on " + issueDate : "Available");
    }
}

class User {
    private int id;
    private String name;
    private Book issuedBook;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.issuedBook = null;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Book getIssuedBook() { return issuedBook; }
    public void setIssuedBook(Book book) { this.issuedBook = book; }

    @Override
    public String toString() {
        return id + " | " + name + " | " +
               (issuedBook != null ? "Issued: " + issuedBook.getTitle() : "No Book Issued");
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book b) { books.add(b); }
    public void addUser(User u) { users.add(u); }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (Book b : books) System.out.println(b);
        }
    }

    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
        } else {
            for (User u : users) System.out.println(u);
        }
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null || user == null) {
            System.out.println("Invalid book or user ID!");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book already issued!");
            return;
        }
        if (user.getIssuedBook() != null) {
            System.out.println("User already has a book issued!");
            return;
        }

        book.setIssued(true, LocalDate.now());
        user.setIssuedBook(book);
        System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName() +
                           " on " + book.getIssueDate());
    }

    public void returnBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null || user == null || user.getIssuedBook() == null) {
            System.out.println("Invalid return operation!");
            return;
        }

        if (user.getIssuedBook().getId() == book.getId()) {
            book.setIssued(false, null);
            user.setIssuedBook(null);
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("This user didn't issue this book!");
        }
    }

    private Book findBook(int id) {
        for (Book b : books) if (b.getId() == id) return b;
        return null;
    }

    private User findUser(int id) {
        for (User u : users) if (u.getId() == id) return u;
        return null;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. View Books");
            System.out.println("4. View Users");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); 

            switch (ch) {
                case 1: // Add Book
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    lib.addBook(new Book(bid, title, author));
                    System.out.println("Book added!");
                    break;

                case 2: // Add User
                    System.out.print("Enter User ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    lib.addUser(new User(uid, name));
                    System.out.println("User added!");
                    break;

                case 3: lib.viewBooks(); break;
                case 4: lib.viewUsers(); break;

                case 5: // Issue Book
                    System.out.print("Enter Book ID: ");
                    int ibid = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int iuid = sc.nextInt();
                    lib.issueBook(ibid, iuid);
                    break;

                case 6: // Return Book
                    System.out.print("Enter Book ID: ");
                    int rb = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int ru = sc.nextInt();
                    lib.returnBook(rb, ru);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
