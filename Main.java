import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the Library Management System.
 */
public class Main {
    private static final String DATA_DIR = "data";

    public static void main(String[] args) {
        Library library = new Library();
        try {
            library.load(DATA_DIR);
        } catch (IOException e) {
            System.out.println("Could not load saved data: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addBook(library, scanner); break;
                    case "2": removeBook(library, scanner); break;
                    case "3": listBooks(library); break;
                    case "4": searchBooks(library, scanner); break;
                    case "5": addMember(library, scanner); break;
                    case "6": listMembers(library); break;
                    case "7": checkOut(library, scanner); break;
                    case "8": returnBook(library, scanner); break;
                    case "0":
                        library.save(DATA_DIR);
                        System.out.println("Data saved. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                }
            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Add book");
        System.out.println("2. Remove book");
        System.out.println("3. List all books");
        System.out.println("4. Search books");
        System.out.println("5. Add member");
        System.out.println("6. List members");
        System.out.println("7. Check out a book");
        System.out.println("8. Return a book");
        System.out.println("0. Save and exit");
        System.out.print("Choose an option: ");
    }

    /** Reads a line and removes the '|' character, which is used as a file separator. */
    private static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim().replace("|", "/");
    }

    private static void addBook(Library library, Scanner scanner) throws LibraryException {
        String isbn = ask(scanner, "ISBN: ");
        String title = ask(scanner, "Title: ");
        String author = ask(scanner, "Author: ");
        if (isbn.isEmpty() || title.isEmpty() || author.isEmpty()) {
            throw new LibraryException("ISBN, title and author cannot be empty.");
        }
        library.addBook(new Book(isbn, title, author));
        System.out.println("Book added.");
    }

    private static void removeBook(Library library, Scanner scanner) throws LibraryException {
        library.removeBook(ask(scanner, "ISBN of the book to remove: "));
        System.out.println("Book removed.");
    }

    private static void listBooks(Library library) {
        Collection<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("The library has no books yet.");
            return;
        }
        books.forEach(System.out::println);
    }

    private static void searchBooks(Library library, Scanner scanner) {
        List<Book> results = library.search(ask(scanner, "Search (title or author): "));
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void addMember(Library library, Scanner scanner) throws LibraryException {
        String id = ask(scanner, "Member ID: ");
        String name = ask(scanner, "Name: ");
        if (id.isEmpty() || name.isEmpty()) {
            throw new LibraryException("ID and name cannot be empty.");
        }
        library.addMember(new Member(id, name));
        System.out.println("Member added.");
    }

    private static void listMembers(Library library) {
        Collection<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        for (Member m : members) {
            System.out.println(m + " - books borrowed: " + library.countBorrowedBy(m.getId()));
        }
    }

    private static void checkOut(Library library, Scanner scanner) throws LibraryException {
        String isbn = ask(scanner, "ISBN of the book: ");
        String memberId = ask(scanner, "Member ID: ");
        library.checkOut(isbn, memberId);
        System.out.println("Book checked out.");
    }

    private static void returnBook(Library library, Scanner scanner) throws LibraryException {
        library.returnBook(ask(scanner, "ISBN of the book: "));
        System.out.println("Book returned.");
    }
}
