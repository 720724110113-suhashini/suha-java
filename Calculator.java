
class Calculator {

    // Add two integers
    void add(int a, int b) {
        System.out.println("Integer Addition: " + (a + b));
    }

    // Add two double values
    void add(double a, double b) {
        System.out.println("Double Addition: " + (a + b));
    }

    // Add int and double
    void add(int a, double b) {
        System.out.println("Int and Double Addition: " + (a + b));
    }

    // Add three integers
    void add(int a, int b, int c) {
        System.out.println("Three Values Addition: " + (a + b + c));
    }

    // Add multiple integers
    void add(int... numbers) {
        int sum = 0;

        for (int n : numbers) {
            sum = sum + n;
        }

        System.out.println("Varargs Addition: " + sum);
    }

    // Area of circle
    void area(double radius) {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }

    // Area of rectangle
    void area(int length, int width) {
        System.out.println("Rectangle Area: " + (length * width));
    }

    // Area of triangle
    void area(double base, double height, boolean flag) {
        System.out.println("Triangle Area: " + (0.5 * base * height));
    }

    public static void main(String[] args) {

        Calculator obj = new Calculator();

        obj.add(5, 10);
        obj.add(5.5, 10.5);
        obj.add(5, 10.5);
        obj.add(1, 2, 3);
        obj.add(1, 2, 3, 4);

        obj.area(5.0);
        obj.area(10, 20);
        obj.area(10.0, 5.0, true);
    }
}

