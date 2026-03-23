package library;

class EducationalBook extends Book {

    public EducationalBook(String title) {
        super(title);
    }

    @Override
    public void displayBook() {
        System.out.println("Educational Book: " + title);
    }
}