/**
 * Odd or even check using bitwise AND.
 *
 * The least significant bit decides parity: n & 1 keeps only that bit.
 * If the last bit is 1, the number is odd; if 0, it is even.
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac OddEvenCheck.java && java OddEvenCheck
 */
public class OddEvenCheck {

    // ========== ODD / EVEN CHECK ==========
    private static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    public static void main(String[] args) {
        System.out.println("34567866 is odd? " + isOdd(34567866));
        System.out.println("34567869 is odd? " + isOdd(34567869));
    }
}
