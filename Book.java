public class Book {

    private String title;
    private String author;
    private double price;

    // Default Constructor
    public Book() {
        title = "Java Basics";
        author = "Unknown";
        price = 300;
    }

    // Parameterised Constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Overloaded Constructor
    public Book(String title, double price) {
        this.title = title;
        this.author = "Not Assigned";
        this.price = price;
    }

    // Display Method
    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        // Object using default constructor
        Book b1 = new Book();

        // Object using parameterised constructor
        Book b2 = new Book("Python", "Guido", 500);

        // Object using overloaded constructor
        Book b3 = new Book("JavaScript", 450);

        b1.display();
        b2.display();
        b3.display();
    }
}