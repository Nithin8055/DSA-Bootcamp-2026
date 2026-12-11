/**
 * Power of two check using n & (n - 1).
 *
 * A power of two has exactly one bit set. Subtracting 1 flips the
 * lowest set bit and every bit below it, so ANDing with the original
 * leaves 0 only when there is a single set bit. The n > 0 check
 * excludes 0, which would otherwise wrongly pass.
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac PowerOfTwoCheck.java && java PowerOfTwoCheck
 */
public class PowerOfTwoCheck {

    // ========== POWER OF TWO CHECK ==========
    private static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println("Is 16 a power of 2? " + isPowerOfTwo(16));
        System.out.println("Is 18 a power of 2? " + isPowerOfTwo(18));
        System.out.println("Is 0 a power of 2? " + isPowerOfTwo(0));
    }
}
