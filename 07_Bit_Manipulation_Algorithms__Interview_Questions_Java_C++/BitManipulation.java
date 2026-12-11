package bitm;

public class BitManipulation {

    // ========== MAIN: DEMOS ==========
    public static void main(String[] args) {
        System.out.println("Binary of 17 is " + decimalToBinary(17));
        System.out.println("Binary 101 is " + binaryToDecimal("101") + " in decimal");

        System.out.println("5 & 6 = " + (5 & 6));
        System.out.println("5 | 6 = " + (5 | 6));
        System.out.println("5 ^ 6 = " + (5 ^ 6));
        System.out.println("~5 = " + (~5));
        System.out.println("5 << 1 = " + (5 << 1));
        System.out.println("5 >> 1 = " + (5 >> 1));

        System.out.println("34567866 is odd? " + isOdd(34567866));
        System.out.println("34567869 is odd? " + isOdd(34567869));

        System.out.println("3rd bit of 10 (1010) is set? " + isKthBitSet(10, 3));
        System.out.println("2nd bit of 10 (1010) is set? " + isKthBitSet(10, 2));

        System.out.println("Is 16 a power of 2? " + isPowerOfTwo(16));
        System.out.println("Is 18 a power of 2? " + isPowerOfTwo(18));
        System.out.println("Is 0 a power of 2? " + isPowerOfTwo(0));
    }

    // ========== DECIMAL -> BINARY ==========
    // Repeatedly take n % 2 (the last bit), then n / 2.
    // The bits come out least significant first, so reverse them.
    // Time: O(log n), Space: O(log n)
    private static String decimalToBinary(int n) {
        if (n == 0) {
            return "0";
        }
        StringBuilder res = new StringBuilder();
        while (n > 0) {
            res.append(n % 2);
            n = n / 2;
        }
        return res.reverse().toString();
    }

    // ========== BINARY -> DECIMAL ==========
    // Walk from the last character (least significant bit) to the first,
    // adding bit * 2^position each time.
    // Time: O(length), Space: O(1)
    private static int binaryToDecimal(String bin) {
        int res = 0;
        int m = 1;
        for (int i = bin.length() - 1; i >= 0; i--) {
            int lastBit = bin.charAt(i) - '0';
            res += m * lastBit;
            m *= 2;
        }
        return res;
    }

    // ========== ODD / EVEN CHECK ==========
    // The last bit is 1 only for odd numbers. n & 1 keeps just that bit.
    // Time: O(1)
    private static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // ========== CHECK K-TH BIT (1-indexed from the right) ==========
    // Shift right by (k - 1) so the k-th bit lands in position 0, then mask with & 1.
    // Time: O(1)
    private static boolean isKthBitSet(int n, int k) {
        return ((n >> (k - 1)) & 1) == 1;
    }

    // ========== POWER OF TWO CHECK ==========
    // Powers of two have exactly one set bit. n & (n - 1) clears the lowest set bit,
    // so the result is 0 only when n has a single set bit.
    // 0 is excluded because it is not a power of two and 0 & (-1) == 0 would wrongly pass.
    // Time: O(1)
    private static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
