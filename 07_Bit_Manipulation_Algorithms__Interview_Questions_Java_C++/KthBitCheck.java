/**
 * Checking whether the k-th bit of a number is set.
 *
 * Positions are counted from the right, starting at 1 for the LSB.
 * Shift right by (k - 1) so the target bit moves to position 0, then
 * mask with & 1 to keep only that bit.
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac KthBitCheck.java && java KthBitCheck
 */
public class KthBitCheck {

    // ========== CHECK K-TH BIT (1-indexed from the right) ==========
    private static boolean isKthBitSet(int n, int k) {
        return ((n >> (k - 1)) & 1) == 1;
    }

    public static void main(String[] args) {
        System.out.println("3rd bit of 10 (1010) is set? " + isKthBitSet(10, 3));
        System.out.println("2nd bit of 10 (1010) is set? " + isKthBitSet(10, 2));
    }
}
