class Book {
    String title;
    double price;
    String author;

    Book() {
        title = "Unknown";
        price = 0.0;
        author = "Anonymous";
    }

    Book(String title, double price) {
        this.title = title;
        this.price = price;
        author = "Anonymous";
    }

    Book(String title, double price, String author) {
        this.title = title;
        this.price = price;
        this.author = author;
    }

    void show() {
        System.out.println(title + " | " + price + " | " + author);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java", 499.0);
        Book b3 = new Book("OOP", 299.0, "Balagurusamy");
        b1.show();
        b2.show();
        b3.show();
    }
}
