/**
 * Thrown when a library operation cannot be completed
 * (e.g. book not found, book already borrowed, borrow limit reached).
 */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
