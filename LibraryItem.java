public abstract class LibraryItem implements Available {

    private int id;
    private String title;
    private boolean borrowed;

    public LibraryItem(int id, String title) {

        this.id = id;
        this.title = title;
        borrowed = false;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrowItem() {
        borrowed = true;
    }

    public void returnItem() {
        borrowed = false;
    }

    public abstract String getType();

    public abstract String getDetails();

}