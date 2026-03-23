package library;

class FictionBook extends Book {

    public FictionBook(String title) {
        super(title);
    }

    @Override
    public void displayBook() {
        System.out.println("Fiction Book: " + title);
    }
}