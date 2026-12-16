
class Printer {

    void print(int a) {
        System.out.println("Integer: " + a);
    }

    void print(long a) {
        System.out.println("Long: " + a);
    }

    void print(double a) {
        System.out.println("Double: " + a);
    }

    void print(char a) {
        System.out.println("Character: " + a);
    }

    void print(String a) {
        System.out.println("String: " + a);
    }

    void print(int[] a) {
        System.out.print("Array: ");

        for (int n : a) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    void print(Object a) {
        System.out.println("Object: " + a);
    }

    void print(String... a) {
        System.out.print("Strings: ");

        for (String s : a) {
            System.out.print(s + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        p.print(10);
        p.print(100L);
        p.print(10.5);
        p.print('A');
        p.print("Java");

        p.print(new int[]{1, 2, 3});

        Integer num = 50;
        p.print((Object) num);

        p.print("Hello", "World");

        p.print(new String[]{"Java", "Python"});
    }
}

