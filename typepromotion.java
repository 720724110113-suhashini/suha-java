
class TypePromotion {

    public static void main(String[] args) {

        // 1. byte + byte
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        System.out.println("Type = " + result1.getClass().getSimpleName());


        // 2. char + int
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("Char + Int = " + result2);
        System.out.println("Type = " + result2.getClass().getSimpleName());


        // 3. Compound assignment
        int x = 10;
        x *= 2.5;

        System.out.println("Compound Assignment = " + x);


        // 4. Integer division
        int p = 10;
        int q = 3;

        System.out.println("Integer Division = " + (p / q));

        System.out.println("Float Division = " + (10.0 / 3));


        // 5. Float precision
        int value = 123456789;

        float f = value;

        System.out.println("Original Integer = " + value);
        System.out.println("Float Value = " + f);
    }
}

