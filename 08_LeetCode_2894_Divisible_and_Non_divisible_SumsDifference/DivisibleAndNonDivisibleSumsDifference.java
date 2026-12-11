/**
 * LeetCode 2894: Divisible and Non-divisible Sums Difference.
 *
 * Given two integers n and m:
 *   num1 = sum of all integers in [1, n] that are NOT divisible by m
 *   num2 = sum of all integers in [1, n] that ARE divisible by m
 * Return num1 - num2.
 *
 * Instead of looping from 1 to n, this uses the arithmetic series formula
 * sum(1..n) = n * (n + 1) / 2 to compute both sums directly.
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac DivisibleAndNonDivisibleSumsDifference.java && java DivisibleAndNonDivisibleSumsDifference
 */
public class DivisibleAndNonDivisibleSumsDifference {

    // ========== SUM OF 1..n (ARITHMETIC SERIES) ==========
    private static int sumOfRange(int n) {
        return n * (n + 1) / 2;
    }

    // ========== SUM OF MULTIPLES OF m IN [1, n] ==========
    // The multiples of m up to n are m, 2m, 3m, ..., x*m where x = n / m.
    // Factoring out m leaves m * (1 + 2 + ... + x) = m * x * (x + 1) / 2.
    private static int sumOfMultiples(int n, int m) {
        int x = n / m;
        return m * (x * (x + 1) / 2);
    }

    // ========== FULL SOLUTION ==========
    private static int differenceOfSums(int n, int m) {
        int sumAll = sumOfRange(n);
        int num2 = sumOfMultiples(n, m);
        int num1 = sumAll - num2;
        return num1 - num2;
    }

    public static void main(String[] args) {
        System.out.println("differenceOfSums(10, 3) = " + differenceOfSums(10, 3));
        System.out.println("differenceOfSums(5, 6)  = " + differenceOfSums(5, 6));
    }
}
