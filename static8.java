class Book {
    String isbn;
    String title;
    String author;
    static int totalBooks = 0;
    static {
        System.out.println("Library Management System is Ready");
    }
    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }
    void displayDetails() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}
public class static8 {
    public static void main(String[] args) {
        Book b1 = new Book("101", "Java Basics", "James");
        Book b2 = new Book("102", "Python Guide", "John");
        Book b3 = new Book("103", "C Programming", "Dennis");
        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
        Book.displayTotalBooks();
    }
}
