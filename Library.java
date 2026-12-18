import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    // Add a new book to the library
    public void addBook(int id, String title, String author) {
        books.add(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    // Show all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }

    // Find a book by its ID (returns null if not found)
    public Book findBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                return b;
            }
        }
        return null;
    }

    // Issue a book
    public void issueBook(int id) {
        Book b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (b.isIssued) {
            System.out.println("This book is already issued.");
        } else {
            b.isIssued = true;
            System.out.println("Book issued successfully.");
        }
    }

    // Return a book
    public void returnBook(int id) {
        Book b = findBook(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else if (!b.isIssued) {
            System.out.println("This book was not issued.");
        } else {
            b.isIssued = false;
            System.out.println("Book returned successfully.");
        }
    }
}