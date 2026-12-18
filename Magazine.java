public class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {

        super(id, title);
        this.issueNumber = issueNumber;

    }

    @Override
    public String getType() {
        return "Magazine";
    }

    @Override
    public String getDetails() {
        return "Issue Number: " + issueNumber;
    }

}