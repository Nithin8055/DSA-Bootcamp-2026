/**
 * LeetCode 2894 solution: num1 - num2, where
 *   num1 = sum of integers in [1, n] NOT divisible by m
 *   num2 = sum of integers in [1, n] that ARE divisible by m
 *
 * Built from two building blocks:
 *   sumOfRange(n)        -> n * (n + 1) / 2
 *   sumOfMultiples(n, m) -> m * x * (x + 1) / 2, where x = n / m
 *
 * num1 = sumOfRange(n) - sumOfMultiples(n, m)
 * num2 = sumOfMultiples(n, m)
 * answer = num1 - num2 = sumOfRange(n) - 2 * sumOfMultiples(n, m)
 *
 * BEST/AVERAGE/WORST CASE: O(1) time, O(1) space
 *
 * Run: javac DifferenceOfSums.java && java DifferenceOfSums
 */
public class DifferenceOfSums {

    private static int sumOfRange(int n) {
        return n * (n + 1) / 2;
    }

    private static int sumOfMultiples(int n, int m) {
        int x = n / m;
        return m * (x * (x + 1) / 2);
    }

    // ========== FULL SOLUTION ==========
    private static int differenceOfSums(int n, int m) {
        int num2 = sumOfMultiples(n, m);
        int num1 = sumOfRange(n) - num2;
        return num1 - num2;
    }

    public static void main(String[] args) {
        System.out.println("differenceOfSums(10, 3) = " + differenceOfSums(10, 3));
        System.out.println("differenceOfSums(5, 6)  = " + differenceOfSums(5, 6));
    }
}
