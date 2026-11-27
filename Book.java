/**
 * Represents a book in the library.
 */
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private String borrowedBy; // member ID, or null if available

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.borrowedBy = null;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getBorrowedBy() { return borrowedBy; }
    public void setBorrowedBy(String memberId) { this.borrowedBy = memberId; }
    public boolean isAvailable() { return borrowedBy == null; }

    @Override
    public String toString() {
        String status = isAvailable() ? "Available" : "Borrowed by " + borrowedBy;
        return String.format("[%s] \"%s\" by %s - %s", isbn, title, author, status);
    }
}
