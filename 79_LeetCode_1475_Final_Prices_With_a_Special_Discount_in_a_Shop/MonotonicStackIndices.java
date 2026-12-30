import java.util.Arrays;
import java.util.Stack;

/**
 * LeetCode 1475 - Final Prices With a Special Discount in a Shop
 * Approach 1: Monotonic (increasing) stack of indices.
 *
 * Concept:
 *   For every price we need the next element to the right that is smaller
 *   than or equal to it (a "next smaller or equal element" problem).
 *   Scan left to right and keep the indices of items whose discount is not
 *   found yet. While the current price is <= the price at the stack top,
 *   that top item has found its discount: pop it and subtract.
 *   Items still on the stack at the end get no discount.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac MonotonicStackIndices.java
 *   java MonotonicStackIndices
 */
public class MonotonicStackIndices {

    public static int[] finalPrices(int[] prices) {
        Stack<Integer> stack = new Stack<>(); // indices waiting for a discount
        int[] result = new int[prices.length];

        for (int i = 0; i < prices.length; i++) {
            while (!stack.isEmpty() && prices[i] <= prices[stack.peek()]) {
                int idx = stack.pop();
                result[idx] = prices[idx] - prices[i];
            }
            stack.push(i);
        }

        // No discount for the remaining items
        while (!stack.isEmpty()) {
            int idx = stack.pop();
            result[idx] = prices[idx];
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

