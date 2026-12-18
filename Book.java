public class Book extends LibraryItem {

    private String author;

    public Book(int id, String title, String author) {

        super(id, title);
        this.author = author;

    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public String getDetails() {
        return "Author: " + author;
    }

}