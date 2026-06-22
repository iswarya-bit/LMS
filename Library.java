import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Book Not Found");
            return;
        }
        books.remove(book);
        System.out.println("Book Removed Successfully");

    }

    public Book searchBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId)
                return book;
        }
        return null;
    }

    public void displayBooks() {
        System.out.println("Books in the library:");
        for (Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor());
        }
    }

    public void issueBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Book Not Found " + bookId);
            return;
        }
        if (book.isIssued()) {
            System.out.println("Book Already Issued " + book.getTitle());
            return;
        }
        book.setIssued(true);
        System.out.println("Book Issued Successfully " + book.getTitle());
    }

    public void returnBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book == null) {
            System.out.println("Book Not Found " + bookId);
            return;
        }
        if (!book.isIssued()) {
            System.out.println("Book was not issued " + book.getTitle());
            return;
        }
        book.setIssued(false);
        System.out.println("Book Returned Successfully " + book.getTitle());
    }

    public void displayIssuedBooks() {
        System.out.println("Issued Books in the library:");
        for (Book book : books) {
            if (book.isIssued()) {
                System.out.println(book.getTitle() + " by " + book.getAuthor());
            }
        }
    }
}
