
class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Square");
    }
}

class Renderer {

    // Method overloading
    void draw(Shape s) {
        System.out.println("Shape Method");
    }

    void draw(Circle c) {
        System.out.println("Circle Method");
    }

    void draw(Square s) {
        System.out.println("Square Method");
    }

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Circle c = new Circle();
        Square s = new Square();

        Shape obj1 = c;
        Shape obj2 = s;

        System.out.println("Using Overloading:");

        r.draw(c);
        r.draw(s);
        r.draw(obj1);
        r.draw(obj2);

        System.out.println("Using Overriding:");

        obj1.draw();
        obj2.draw();
    }
}

