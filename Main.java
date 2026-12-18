import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    // Keeps asking until the user types a valid number
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        while (true) {
            System.out.println("\n===== Library Management =====");
            System.out.println("1. Add book");
            System.out.println("2. View all books");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("5. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int id = readInt("Book ID: ");
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    library.addBook(id, title, author);
                    break;
                }
                case 2:
                    library.viewBooks();
                    break;
                case 3:
                    library.issueBook(readInt("Book ID to issue: "));
                    break;
                case 4:
                    library.returnBook(readInt("Book ID to return: "));
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}