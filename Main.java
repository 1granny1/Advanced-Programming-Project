import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Library library = new Library();

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== LIBRARY SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Show Items");
            System.out.println("4. Borrow Item");
            System.out.println("5. Return Item");
            System.out.println("6. Exit");

            System.out.println("Enter choice: ");

            try {

                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter book ID: ");
                        int id = Integer.parseInt(input.nextLine());

                        System.out.print("Enter book title: ");
                        String title = input.nextLine();

                        System.out.print("Enter author: ");
                        String author = input.nextLine();

                        Book book = new Book(id, title, author);

                        if (library.addItem(book)) {
                            System.out.println("Book added!");
                        } else {
                            System.out.println("ID already exists!");
                        }

                        break;

                    case 2:

                        System.out.print("Enter magazine ID: ");
                        int magId = Integer.parseInt(input.nextLine());

                        System.out.print("Enter magazine title: ");
                        String magTitle = input.nextLine();

                        System.out.print("Enter issue number: ");
                        int issue = Integer.parseInt(input.nextLine());

                        Magazine magazine =
                                new Magazine(magId, magTitle, issue);

                        if (library.addItem(magazine)) {
                            System.out.println("Magazine added!");
                        } else {
                            System.out.println("ID already exists!");
                        }

                        break;

                    case 3:

                        library.showItems();

                        break;

                    case 4:

                        System.out.print("Enter item ID: ");
                        int borrowId = Integer.parseInt(input.nextLine());

                        LibraryItem item = library.findItem(borrowId);

                        if (item == null) {
                            System.out.println("Item not found!");
                        } else if (item.isBorrowed()) {
                            System.out.println("Already borrowed!");
                        } else {
                            item.borrowItem();
                            System.out.println("Item borrowed!");
                        }

                        break;

                    case 5:

                        System.out.print("Enter item ID: ");
                        int returnId = Integer.parseInt(input.nextLine());

                        LibraryItem returnItem =
                                library.findItem(returnId);

                        if (returnItem == null) {
                            System.out.println("Item not found!");
                        } else if (!returnItem.isBorrowed()) {
                            System.out.println("Item is not borrowed!");
                        } else {
                            returnItem.returnItem();
                            System.out.println("Item returned!");
                        }

                        break;

                    case 6:

                        System.out.println("Goodbye!");

                        break;

                    default:

                        System.out.println("Invalid choice!");

                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid option !");

            }

        }

        input.close();

    }

}