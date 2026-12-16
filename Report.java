
class Report {

    String title;
    String author;
    int pages;
    String format;
    String colour;

    // 1. Telescoping constructors
    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 0);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    Report(String title, String author, int pages, String format) {
        this(title, author, pages, format, "Black & White");
    }

    Report(String title, String author, int pages,
           String format, String colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // 2. Static factory methods
    static Report quick(String title) {
        return new Report(title);
    }

    static Report full(String title, String author, int pages) {
        return new Report(title, author, pages);
    }

    // 3. Builder pattern
    static class Builder {

        String title;
        String author = "Unknown";
        int pages = 0;
        String format = "PDF";
        String colour = "Black & White";

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(String colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("Format: " + format);
        System.out.println("Colour: " + colour);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        // Telescoping constructor
        Report r1 = new Report("Java Report", "Rahamath", 10);

        // Static factory method
        Report r2 = Report.full("Java Report", "Rahamath", 10);

        // Builder pattern
        Report r3 = new Report.Builder("Java Report")
                .author("Rahamath")
                .pages(10)
                .build();

        System.out.println("Constructor Method");
        r1.display();

        System.out.println("Factory Method");
        r2.display();

        System.out.println("Builder Method");
        r3.display();
    }
}

