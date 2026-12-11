/**
 * Sum of all multiples of m in the range [1, n].
 *
 * The multiples of m up to n are m, 2m, 3m, ..., x*m where x = n / m
 * (integer division). Factoring out m leaves:
 *   m * (1 + 2 + ... + x) = m * x * (x + 1) / 2
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac SumOfMultiples.java && java SumOfMultiples
 */
public class SumOfMultiples {

    // ========== SUM OF MULTIPLES OF m IN [1, n] ==========
    private static int sumOfMultiples(int n, int m) {
        int x = n / m;
        return m * (x * (x + 1) / 2);
    }

    public static void main(String[] args) {
        System.out.println("sumOfMultiples(10, 3) = " + sumOfMultiples(10, 3));
        System.out.println("sumOfMultiples(5, 6)  = " + sumOfMultiples(5, 6));
    }
}
