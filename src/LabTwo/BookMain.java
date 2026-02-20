package LabTwo;

class Book {
    String isbn;
    String title;
    double price;

    Book(String isbn, String title, double price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }

    void applyDiscount(double discountPercentage) {
        price = price - (price * discountPercentage / 100);
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Price: Rs." + price);
        System.out.println();
    }
}

public class BookMain {
    public static void main(String[] args) {
        Book b1 = new Book("978-0132350", "Java Programming", 500);
        Book b2 = new Book("978-0596009", "Head First Java", 800);

        System.out.println("Before Discount:");
        b1.display();
        b2.display();

        b1.applyDiscount(10);

        System.out.println("After Discount:");
        b1.display();
        b2.display();
    }
}
