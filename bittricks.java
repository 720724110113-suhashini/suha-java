
class BitTricks {

    // Swap two numbers using XOR
    static void swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap: a = " + a + ", b = " + b);
    }

    // Check power of 2
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n = n >>> 1;
        }

        return count;
    }

    // Check odd number
    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    // Multiply by 8
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // Divide by 4
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        System.out.println("Power of 2: " + isPowerOfTwo(8));

        System.out.println("Set bits: " + countSetBits(7));

        System.out.println("Is odd: " + isOdd(5));

        System.out.println("Multiply by 8: " + multiplyBy8(5));

        System.out.println("Divide by 4: " + divideBy4(20));

        int n = -8;

        System.out.println("Right shift: " + (n >> 2));
        System.out.println("Unsigned shift: " + (n >>> 2));
    }
}

