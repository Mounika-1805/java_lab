class Book {
    String title;
    String author;
    double price;

    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    void display() {
        System.out.println("Book Title  : " + title);
        System.out.println("Author      : " + author);
        System.out.println("Price       : " + price);
        System.out.println("------------------------");
    }
}

class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book("Java", "Herbert", 450);
        b1.display();
    }
}