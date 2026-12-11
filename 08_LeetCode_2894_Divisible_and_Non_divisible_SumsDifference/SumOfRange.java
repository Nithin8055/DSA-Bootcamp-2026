/**
 * Sum of all integers from 1 to n using the arithmetic series formula.
 *
 * sum(1..n) = n * (n + 1) / 2
 *
 * This avoids an O(n) loop and computes the sum in constant time.
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac SumOfRange.java && java SumOfRange
 */
public class SumOfRange {

    // ========== SUM OF 1..n (ARITHMETIC SERIES) ==========
    private static int sumOfRange(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        System.out.println("sumOfRange(10) = " + sumOfRange(10));
        System.out.println("sumOfRange(5)  = " + sumOfRange(5));
    }
}
