import java.io.*;
import java.util.*;

/**
 * Core logic of the library: books, members, borrowing and persistence.
 */
public class Library {
    public static final int MAX_BOOKS_PER_MEMBER = 3;

    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    // ---------- Books ----------

    public void addBook(Book book) throws LibraryException {
        if (books.containsKey(book.getIsbn())) {
            throw new LibraryException("A book with ISBN " + book.getIsbn() + " already exists.");
        }
        books.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn) throws LibraryException {
        Book book = findBook(isbn);
        if (!book.isAvailable()) {
            throw new LibraryException("Cannot remove a book that is currently borrowed.");
        }
        books.remove(isbn);
    }

    public Book findBook(String isbn) throws LibraryException {
        Book book = books.get(isbn);
        if (book == null) {
            throw new LibraryException("No book found with ISBN " + isbn + ".");
        }
        return book;
    }

    /** Case-insensitive search by title or author. */
    public List<Book> search(String query) {
        String q = query.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q)) {
                results.add(b);
            }
        }
        return results;
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    // ---------- Members ----------

    public void addMember(Member member) throws LibraryException {
        if (members.containsKey(member.getId())) {
            throw new LibraryException("A member with ID " + member.getId() + " already exists.");
        }
        members.put(member.getId(), member);
    }

    public Member findMember(String id) throws LibraryException {
        Member member = members.get(id);
        if (member == null) {
            throw new LibraryException("No member found with ID " + id + ".");
        }
        return member;
    }

    public Collection<Member> getAllMembers() {
        return members.values();
    }

    // ---------- Borrowing ----------

    public void checkOut(String isbn, String memberId) throws LibraryException {
        Book book = findBook(isbn);
        Member member = findMember(memberId);
        if (!book.isAvailable()) {
            throw new LibraryException("This book is already borrowed.");
        }
        if (countBorrowedBy(member.getId()) >= MAX_BOOKS_PER_MEMBER) {
            throw new LibraryException(member.getName() + " has reached the limit of "
                    + MAX_BOOKS_PER_MEMBER + " books.");
        }
        book.setBorrowedBy(member.getId());
    }

    public void returnBook(String isbn) throws LibraryException {
        Book book = findBook(isbn);
        if (book.isAvailable()) {
            throw new LibraryException("This book was not borrowed.");
        }
        book.setBorrowedBy(null);
    }

    public int countBorrowedBy(String memberId) {
        int count = 0;
        for (Book b : books.values()) {
            if (memberId.equals(b.getBorrowedBy())) count++;
        }
        return count;
    }

    // ---------- Persistence ----------

    /** Saves books and members to simple pipe-separated text files. */
    public void save(String dir) throws IOException {
        File folder = new File(dir);
        if (!folder.exists() && !folder.mkdirs()) {
            throw new IOException("Could not create folder: " + dir);
        }
        try (PrintWriter out = new PrintWriter(new FileWriter(new File(folder, "books.txt")))) {
            for (Book b : books.values()) {
                out.println(b.getIsbn() + "|" + b.getTitle() + "|" + b.getAuthor() + "|"
                        + (b.getBorrowedBy() == null ? "" : b.getBorrowedBy()));
            }
        }
        try (PrintWriter out = new PrintWriter(new FileWriter(new File(folder, "members.txt")))) {
            for (Member m : members.values()) {
                out.println(m.getId() + "|" + m.getName());
            }
        }
    }

    /** Loads data saved by {@link #save(String)}. Missing files are ignored. */
    public void load(String dir) throws IOException {
        File membersFile = new File(dir, "members.txt");
        if (membersFile.exists()) {
            try (BufferedReader in = new BufferedReader(new FileReader(membersFile))) {
                String line;
                while ((line = in.readLine()) != null) {
                    String[] p = line.split("\\|", -1);
                    if (p.length >= 2) members.put(p[0], new Member(p[0], p[1]));
                }
            }
        }
        File booksFile = new File(dir, "books.txt");
        if (booksFile.exists()) {
            try (BufferedReader in = new BufferedReader(new FileReader(booksFile))) {
                String line;
                while ((line = in.readLine()) != null) {
                    String[] p = line.split("\\|", -1);
                    if (p.length >= 3) {
                        Book b = new Book(p[0], p[1], p[2]);
                        if (p.length >= 4 && !p[3].isEmpty()) b.setBorrowedBy(p[3]);
                        books.put(b.getIsbn(), b);
                    }
                }
            }
        }
    }
}
