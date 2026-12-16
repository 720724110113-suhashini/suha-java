
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    static final String DEFAULT_COURSE = "General";
    static final double DEFAULT_FEES = 50000.0;

    // Generate email automatically
    static String generateEmail(String name) {
        return name.toLowerCase().replace(" ", "") + "@gmail.com";
    }

    // Constructor 1
    Student(int rollNo, String name) {
        this(rollNo, name, DEFAULT_COURSE,
             DEFAULT_FEES, generateEmail(name));
    }

    // Constructor 2
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course,
             DEFAULT_FEES, generateEmail(name));
    }

    // Constructor 3
    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, generateEmail(name));
    }

    // Constructor 4
    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    // Display student details
    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Fees: " + fees);
        System.out.println("Email: " + email);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahamath");

        Student s2 = new Student(102, "Priya", "Java");

        Student s3 = new Student(103, "Arun", "Python", 60000);

        Student s4 = new Student(104, "Kumar",
                "IT", 70000, "kumar@gmail.com");

        Student s5 = new Student(s1);

        System.out.println("Student 1:");
        s1.display();

        System.out.println("Student 2:");
        s2.display();

        System.out.println("Student 3:");
        s3.display();

        System.out.println("Student 4:");
        s4.display();

        System.out.println("Copied Student:");
        s5.display();

        // Change original student
        s1.name = "Rahul";

        System.out.println("After changing original:");

        System.out.println("Original:");
        s1.display();

        System.out.println("Copied:");
        s5.display();
    }
}

