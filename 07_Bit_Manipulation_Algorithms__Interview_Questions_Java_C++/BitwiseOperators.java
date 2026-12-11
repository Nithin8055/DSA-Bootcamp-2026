/**
 * Bitwise operators: AND (&), OR (|), XOR (^), NOT (~).
 *
 * Each operator works on every bit of the operands independently.
 * NOT uses two's complement in Java, so ~n == -(n + 1).
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac BitwiseOperators.java && java BitwiseOperators
 */
public class BitwiseOperators {

    public static void main(String[] args) {
        System.out.println("5 & 6 = " + (5 & 6));
        System.out.println("5 | 6 = " + (5 | 6));
        System.out.println("5 ^ 6 = " + (5 ^ 6));
        System.out.println("~5 = " + (~5));
    }
}
