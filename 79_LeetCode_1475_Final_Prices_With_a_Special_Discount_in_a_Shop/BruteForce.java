import java.util.Arrays;

/**
 * LeetCode 1475 - Final Prices With a Special Discount in a Shop
 * Approach 2 (bonus): Brute force with a nested loop.
 *
 * Concept:
 *   For each item i, scan to the right and take the first j with
 *   prices[j] <= prices[i] as the discount. If none exists, the price stays.
 *
 * Complexity: Time O(n^2), Space O(n) for the result array
 *
 * Run:
 *   javac BruteForce.java
 *   java BruteForce
 */
public class BruteForce {

    public static int[] finalPrices(int[] prices) {
        int[] result = new int[prices.length];
        for (int i = 0; i < prices.length; i++) {
            result[i] = prices[i];
            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] <= prices[i]) {
                    result[i] = prices[i] - prices[j];
                    break;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] inputs = {
                {8, 4, 6, 2, 3},
                {1, 2, 3, 4, 5},
                {10, 1, 1, 6},
                {5},
                {3, 3, 3}
        };
        for (int[] input : inputs) {
            System.out.println(Arrays.toString(input) + " -> " + Arrays.toString(finalPrices(input)));
        }
        // Expected output:
        // [8, 4, 6, 2, 3] -> [4, 2, 4, 2, 3]
        // [1, 2, 3, 4, 5] -> [1, 2, 3, 4, 5]
        // [10, 1, 1, 6] -> [9, 0, 1, 6]
        // [5] -> [5]
        // [3, 3, 3] -> [0, 0, 3]
    }
}

