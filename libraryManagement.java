import java.util.ArrayList;
abstract class LibraryItem {
    int id;
    String title;
    int year;
    static int totalItems = 0;
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
    }
    LibraryItem() {
        this(0, "Unknown", 0);
    }
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }
   abstract double calculateLateFee(int days);
}
class Book extends LibraryItem {
    String author;
    int pages;
    Book(int id, String title, int year,
         String author, int pages) {
   super(id, title, year);
        this.author = author;
        this.pages = pages;
    }
    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }
    Book(Book other) {
        super(other.id, other.title, other.year);
        this.author = other.author;
        this.pages = other.pages;
    }
    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
   @Override
    double calculateLateFee(int days) {
        return days * 2;
    }
}
class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;
    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }
ReferenceBook() {
        super();
        edition = 0;
        isRestricted = true;
    }
        ReferenceBook(ReferenceBook other) {
        super(other);
        this.edition = other.edition;
        this.isRestricted = other.isRestricted;
    }
    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
    @Override
    double calculateLateFee(int days) {
        if (isRestricted) {
            return 0;
        }
        return super.calculateLateFee(days);
    }
}
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }
    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }
Magazine(Magazine other) {
        super(other.id, other.title, other.year);
        this.issueNumber = other.issueNumber;
        this.publisher = other.publisher;
    }
    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
    @Override
    double calculateLateFee(int days) {
        return days * 1;
    }
}
public class libraryManagement {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );
        Book b2 = new Book();
        Book b3 = new Book(b1);
        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark Allen", 600, 2, true
        );
        Magazine m1 = new Magazine(
            201, "Science Today", 2025,
            15, "ABC Publications"
        );
        Magazine m2 = new Magazine();
        Magazine m3 = new Magazine(m1);
        items.add(b1);
        items.add(b2);
        items.add(b3);
        items.add(r1);
        items.add(m1);
        items.add(m2);
        items.add(m3);
        int delayDays = 5;
        for (LibraryItem item : items) {
            System.out.println("\n--------------------");
            item.display();
            if (item instanceof ReferenceBook
                && ((ReferenceBook) item).isRestricted) {
                System.out.println("Borrowing: Not allowed");
                System.out.println("Late Fee: Rs. 0");
            } else {
                System.out.println(
                    "Late Fee for " + delayDays +
                    " days: Rs. " +
                    item.calculateLateFee(delayDays)
                );
            }
        }
        System.out.println("\nTotal items created: "
                           + LibraryItem.totalItems);
    }
}

