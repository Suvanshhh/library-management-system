import java.util.*;

// Common interface for borrowable items
interface Borrowable {
    void borrowItem(int days) throws Exception;
    void returnItem();
    boolean isAvailable();
    double calculateFine(int overdueDays);
}

// Interface for playable items
interface Playable {
    void play();
}

// Base abstract class for all library items
abstract class LibraryItem implements Borrowable {
    private int itemId;
    private String title;
    private String author;
    private boolean available;
    private int borrowedDays;

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.available = true;
        this.borrowedDays = 0;
    }

    public int getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    @Override
    public void borrowItem(int days) throws Exception {
        if (!available) {
            throw new Exception("Item already borrowed: " + title);
        }
        if (days <= 0) {
            throw new Exception("Borrowing duration must be positive.");
        }
        this.available = false;
        this.borrowedDays = days;
        System.out.println(title + " borrowed for " + days + " days.");
    }

    @Override
    public void returnItem() {
        this.available = true;
        this.borrowedDays = 0;
        System.out.println(title + " returned.");
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays > 0 ? overdueDays * 10.0 : 0.0; // Rs 10 per day
    }

    public abstract void showDetails();
}

// Book class
class Book extends LibraryItem {
    private int pageCount;

    public Book(int itemId, String title, String author, int pageCount) {
        super(itemId, title, author);
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    @Override
    public void showDetails() {
        System.out.println("Book: " + getTitle() + " | Pages: " + pageCount);
    }
}

// Audiobook class
class Audiobook extends LibraryItem implements Playable {
    private int duration; // in minutes

    public Audiobook(int itemId, String title, String author, int duration) {
        super(itemId, title, author);
        this.duration = duration;
    }

    @Override
    public void play() {
        System.out.println("Playing audiobook: " + getTitle() + " (" + duration + " mins)");
    }

    @Override
    public void showDetails() {
        System.out.println("Audiobook: " + getTitle() + " | Duration: " + duration + " mins");
    }
}

// E-magazine class
class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(int itemId, String title, String author, int issueNumber) {
        super(itemId, title, author);
        this.issueNumber = issueNumber;
    }

    public void archiveIssue() {
        System.out.println("Archiving issue #" + issueNumber + " of " + getTitle());
    }

    @Override
    public void showDetails() {
        System.out.println("E-Magazine: " + getTitle() + " | Issue: " + issueNumber);
    }
}

// Library system manager
class LibrarySystem {
    private Map<Integer, LibraryItem> items;

    public LibrarySystem() {
        items = new HashMap<>();
    }

    public void addItem(LibraryItem item) {
        items.put(item.getItemId(), item);
    }

    public void borrowItem(int itemId, String durationStr) {
        try {
            int days = Integer.parseInt(durationStr);
            LibraryItem item = items.get(itemId);
            if (item == null) throw new Exception("Item ID not found.");
            item.borrowItem(days);
        } catch (NumberFormatException e) {
            System.err.println("Invalid duration format. Enter numbers only.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void returnItem(int itemId, int overdueDays) {
        try {
            LibraryItem item = items.get(itemId);
            if (item == null) throw new Exception("Item ID not found.");
            double fine = item.calculateFine(overdueDays);
            item.returnItem();
            if (fine > 0) {
                System.out.println("Fine for overdue: Rs " + fine);
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void searchItemByTitle(String keyword) {
        System.out.println("Search results for: " + keyword);
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                item.showDetails();
            }
        }
    }
    public LibraryItem getItem(int itemId) {
    return items.get(itemId);
}

public void showAllItems() {
    for (LibraryItem item : items.values()) {
        item.showDetails();
    }
}

}

// Main test class

public class LibraNetTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibrarySystem library = new LibrarySystem();

        // Pre-loaded sample items
        library.addItem(new Book(1, "Java Basics", "John Doe", 350));
        library.addItem(new Audiobook(2, "Learn Java", "Jane Smith", 120));
        library.addItem(new EMagazine(3, "Tech Today", "Editor X", 45));

        int choice;
        do {
            System.out.println("\n===== LibraNet Menu =====");
            System.out.println("1. Borrow Item");
            System.out.println("2. Return Item");
            System.out.println("3. Search Item by Title");
            System.out.println("4. Play Audiobook");
            System.out.println("5. Archive E-Magazine");
            System.out.println("6. Show All Items");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            while (!sc.hasNextInt()) {  // error handling
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    int borrowId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter duration in days: ");
                    String duration = sc.nextLine();
                    library.borrowItem(borrowId, duration);
                    break;

                case 2:
                    System.out.print("Enter Item ID: ");
                    int returnId = sc.nextInt();
                    System.out.print("Enter overdue days: ");
                    int overdue = sc.nextInt();
                    library.returnItem(returnId, overdue);
                    break;

                case 3:
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    library.searchItemByTitle(keyword);
                    break;

                case 4:
                    System.out.print("Enter Audiobook ID: ");
                    int audioId = sc.nextInt();
                    LibraryItem audioItem = library.getItem(audioId);
                    if (audioItem instanceof Audiobook) {
                        ((Audiobook) audioItem).play();
                    } else {
                        System.out.println("Not an Audiobook.");
                    }
                    break;

                case 5:
                    System.out.print("Enter E-Magazine ID: ");
                    int magId = sc.nextInt();
                    LibraryItem magItem = library.getItem(magId);
                    if (magItem instanceof EMagazine) {
                        ((EMagazine) magItem).archiveIssue();
                    } else {
                        System.out.println("Not an E-Magazine.");
                    }
                    break;

                case 6:
                    System.out.println("All items in library:");
                    library.showAllItems();
                    break;

                case 0:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
