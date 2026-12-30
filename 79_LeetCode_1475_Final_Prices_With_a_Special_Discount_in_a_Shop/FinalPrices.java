import java.util.Arrays;
import java.util.Stack;

/**
 * LeetCode 1475 - Final Prices With a Special Discount in a Shop
 * Combined demo: runs both approaches on every test case and checks that they
 * agree.
 *
 * Approaches:
 *   1. Monotonic stack of indices - Time O(n),   Space O(n)
 *   2. Brute force nested loop    - Time O(n^2), Space O(n)
 *
 * Run:
 *   javac FinalPrices.java
 *   java FinalPrices
 */
public class FinalPrices {

    public static int[] monotonicStack(int[] prices) {
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[prices.length];

        for (int i = 0; i < prices.length; i++) {
            while (!stack.isEmpty() && prices[i] <= prices[stack.peek()]) {
                int idx = stack.pop();
                result[idx] = prices[idx] - prices[i];
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            int idx = stack.pop();
            result[idx] = prices[idx];
        }
        return result;
    }

    public static int[] bruteForce(int[] prices) {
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
            int[] first = monotonicStack(input);
            int[] second = bruteForce(input);
            System.out.println(Arrays.toString(input) + " -> " + Arrays.toString(first)
                    + " (approaches agree: " + Arrays.equals(first, second) + ")");
        }
        // Expected output:
        // [8, 4, 6, 2, 3] -> [4, 2, 4, 2, 3] (approaches agree: true)
        // [1, 2, 3, 4, 5] -> [1, 2, 3, 4, 5] (approaches agree: true)
        // [10, 1, 1, 6] -> [9, 0, 1, 6] (approaches agree: true)
        // [5] -> [5] (approaches agree: true)
        // [3, 3, 3] -> [0, 0, 3] (approaches agree: true)
    }
}

