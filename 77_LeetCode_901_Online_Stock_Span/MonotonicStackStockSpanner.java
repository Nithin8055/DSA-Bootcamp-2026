/**
 * LeetCode 901 - Online Stock Span
 * Approach 2: Monotonic decreasing stack of {price, span} pairs.
 *
 * Concept:
 *   Each stack entry remembers a price and its span (how many consecutive days,
 *   ending on that day, had a price <= it). For a new price:
 *     - span starts at 1 (today);
 *     - while the top price is <= the new price, pop it and add its span
 *       (those days are already counted inside that span);
 *     - push {price, span}.
 *   The previous answers are reused, so no day is walked over twice.
 *
 * Complexity: Time O(1) amortized per call (O(n) for n calls),
 *             Space O(n) in the worst case (strictly decreasing prices)
 *
 * Run:
 *   javac MonotonicStackStockSpanner.java
 *   java MonotonicStackStockSpanner
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MonotonicStackStockSpanner {

    private final Deque<int[]> stack = new ArrayDeque<>(); // {price, span}

    public int next(int price) {
        int span = 1;
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }
        stack.push(new int[]{price, span});
        return span;
    }

    public static void main(String[] args) {
        int[][] cases = {
                {100, 80, 60, 70, 60, 75, 85},
                {50, 45, 40, 35, 30, 46, 51},
                {10, 20, 30, 40},
                {40, 30, 20, 10},
                {5, 5, 5}
        };
        for (int[] prices : cases) {
            MonotonicStackStockSpanner spanner = new MonotonicStackStockSpanner();
            int[] spans = new int[prices.length];
            for (int i = 0; i < prices.length; i++) {
                spans[i] = spanner.next(prices[i]);
            }
            System.out.println(Arrays.toString(prices) + " -> " + Arrays.toString(spans));
        }
        // Expected output:
        // [100, 80, 60, 70, 60, 75, 85] -> [1, 1, 1, 2, 1, 4, 6]
        // [50, 45, 40, 35, 30, 46, 51] -> [1, 1, 1, 1, 1, 5, 7]
        // [10, 20, 30, 40] -> [1, 2, 3, 4]
        // [40, 30, 20, 10] -> [1, 1, 1, 1]
        // [5, 5, 5] -> [1, 2, 3]
    }
}

