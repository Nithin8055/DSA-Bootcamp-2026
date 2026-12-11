/**
 * Bit shift operators: left shift (<<) and right shift (>>).
 *
 * Left shift moves every bit left and fills with 0 (equivalent to * 2).
 * Right shift moves every bit right and drops the LSB (equivalent to
 * / 2, floor, for non-negative numbers).
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac BitShiftOperators.java && java BitShiftOperators
 */
public class BitShiftOperators {

    public static void main(String[] args) {
        System.out.println("5 << 1 = " + (5 << 1));
        System.out.println("5 >> 1 = " + (5 >> 1));
    }
}
