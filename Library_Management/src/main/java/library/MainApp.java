package library;

public class MainApp {

    public static void main(String[] args) {

        Book b1 = BookFactory.createBook("fiction", "Harry Potter");

        Member m1 = new Member("John");

        LibraryManager manager = LibraryManager.getInstance();

        manager.borrowBook(b1, m1);

        manager.showBorrowedBooks();

        manager.returnBook(b1);

        manager.showBorrowedBooks();
    }
}