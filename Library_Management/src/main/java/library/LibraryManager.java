package library;
import java.util.ArrayList;

public class LibraryManager {
    private static LibraryManager instance;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    private LibraryManager() {}

    public static LibraryManager getInstance() {
        if (instance == null) {
            instance = new LibraryManager();
        }
        return instance;
    }
    public void borrowBook(Book book, Member member) {
        book.borrow();
        borrowedBooks.add(book);
        System.out.println(member.getName() + " borrowed: " + book.title);
    }
    public void returnBook(Book book) {
        book.returnBook();
        borrowedBooks.remove(book);

        System.out.println(book.title + " returned.");
    }
    public void showBorrowedBooks() {
        for (Book b : borrowedBooks) {
            b.displayBook();
        }
    }
}