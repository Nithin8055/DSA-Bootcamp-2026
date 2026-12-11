/**
 * Binary to decimal conversion.
 *
 * Starts from the least significant bit and adds bit * 2^position.
 *
 * BEST/AVERAGE/WORST CASE: O(length) time, O(1) space
 *
 * Run: javac BinaryToDecimal.java && java BinaryToDecimal
 */
public class BinaryToDecimal {

    // ========== BINARY -> DECIMAL ==========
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

    public static void main(String[] args) {
        System.out.println("Binary 101 is " + binaryToDecimal("101") + " in decimal");
    }
}
