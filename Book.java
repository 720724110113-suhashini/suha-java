
class Book {

    String title;
    String author;
    double price;

    // Constructor 1
    Book(String title) {
        this(title, "Unknown", 0);
    }

    // Constructor 2
    Book(String title, String author) {
        this(title, author, 500);
    }

    // Constructor 3
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println(title + " " + author + " " + price);
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    // Borrow one book
    void borrow(Book b) {
        System.out.println(name + " borrowed " + b.title);
    }

    // Borrow with number of days
    void borrow(Book b, int days) {
        System.out.println(name + " borrowed " + b.title
                + " for " + days + " days");
    }

    // Borrow multiple books
    void borrow(Book... books) {
        System.out.println(name + " borrowed multiple books:");

        for (Book b : books) {
            System.out.println(b.title);
        }
    }

    // Fine for normal member
    long calculateFine(int days) {
        return days * 200;
    }

    // Fine using milliseconds
    long calculateFine(long milliseconds) {
        long days = milliseconds / 86400000;
        return days * 200;
    }

    // Fine for premium member
    long calculateFine(int days, boolean isPremiumMember) {

        long fine = days * 200;

        if (isPremiumMember) {
            fine = fine / 2;
        }

        return fine;
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java");
        Book b2 = new Book("Python", "James");
        Book b3 = new Book("HTML", "John", 600);

        Member m = new Member("Rahamath");

        System.out.println("Book Details:");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("\nBorrow Details:");

        m.borrow(b1);
        m.borrow(b2, 7);
        m.borrow(b1, b2, b3);

        System.out.println("\nLibrary Fine:");

        System.out.println("Normal Fine: " + m.calculateFine(5));

        System.out.println("Milliseconds Fine: "
                + m.calculateFine(432000000L));

        System.out.println("Premium Fine: "
                + m.calculateFine(5, true));
    }
}

