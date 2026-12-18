public class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    // Constructor: runs when we create a new book
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false; // a new book is available
    }

    // Prints the book's details
    public void display() {
        String status = isIssued ? "Issued" : "Available";
        System.out.println(id + " | " + title + " | " + author + " | " + status);
    }
}