package library;
import java.time.LocalDate;

public abstract class Book {

    protected String title;
    protected boolean isBorrowed;
    protected LocalDate dueDate;

    public Book(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    public void borrow() {
        isBorrowed = true;
        dueDate = LocalDate.now().plusDays(7);
    }

    public void returnBook() {
        isBorrowed = false;
        dueDate = null;
    }

    public abstract void displayBook();
}