package library;

class BookFactory {

    public static Book createBook(String type, String title) {

        if (type.equalsIgnoreCase("fiction")) {
            return new FictionBook(title);

        } else if (type.equalsIgnoreCase("education")) {
            return new EducationalBook(title);
        }

        return null;
    }
}