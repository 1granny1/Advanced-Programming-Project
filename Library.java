import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items;

    public Library() {
        items = new ArrayList<>();
    }


    public boolean addItem(LibraryItem item) {

        if (findItem(item.getId()) != null) {
            return false;
        }

        items.add(item);
        return true;

    }


    public void showItems() {

        if (items.isEmpty()) {
            System.out.println("No items in the library.");
        }

        for (LibraryItem item : items) {

            System.out.println("ID: " + item.getId());
            System.out.println("Title: " + item.getTitle());
            System.out.println("Type: " + item.getType());
            System.out.println(item.getDetails());

            if (item.isBorrowed()) {
                System.out.println("Status: Borrowed");
            } else {
                System.out.println("Status: Available");
            }

            System.out.println("-------------------");

        }

    }


    public LibraryItem findItem(int id) {

        for (LibraryItem item : items) {

            if (item.getId() == id) {
                return item;
            }

        }

        return null;

    }

}