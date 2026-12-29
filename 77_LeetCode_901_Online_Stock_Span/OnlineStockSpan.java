/**
 * LeetCode 901 - Online Stock Span
 * Combined demo: runs both StockSpanner designs on every test case and checks
 * that they agree.
 *
 * Approaches:
 *   1. Brute force      - Time O(n) per call, Space O(n)
 *   2. Monotonic stack  - Time O(1) amortized per call, Space O(n)
 *
 * Run:
 *   javac OnlineStockSpan.java
 *   java OnlineStockSpan
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class OnlineStockSpan {

    static class BruteForceSpanner {
        private final List<Integer> prices = new ArrayList<>();

        int next(int price) {
            prices.add(price);
            int span = 0;
            for (int i = prices.size() - 1; i >= 0 && prices.get(i) <= price; i--) {
                span++;
            }
            return span;
        }
    }

    static class StackSpanner {
        private final Deque<int[]> stack = new ArrayDeque<>(); // {price, span}

        int next(int price) {
            int span = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= price) {
                span += stack.pop()[1];
            }
            stack.push(new int[]{price, span});
            return span;
        }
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
            BruteForceSpanner slow = new BruteForceSpanner();
            StackSpanner fast = new StackSpanner();
            int[] slowSpans = new int[prices.length];
            int[] fastSpans = new int[prices.length];
            for (int i = 0; i < prices.length; i++) {
                slowSpans[i] = slow.next(prices[i]);
                fastSpans[i] = fast.next(prices[i]);
            }
            System.out.println(Arrays.toString(prices) + " -> " + Arrays.toString(fastSpans)
                    + " (approaches agree: " + Arrays.equals(slowSpans, fastSpans) + ")");
        }
        // Expected output:
        // [100, 80, 60, 70, 60, 75, 85] -> [1, 1, 1, 2, 1, 4, 6] (approaches agree: true)
        // [50, 45, 40, 35, 30, 46, 51] -> [1, 1, 1, 1, 1, 5, 7] (approaches agree: true)
        // [10, 20, 30, 40] -> [1, 2, 3, 4] (approaches agree: true)
        // [40, 30, 20, 10] -> [1, 1, 1, 1] (approaches agree: true)
        // [5, 5, 5] -> [1, 2, 3] (approaches agree: true)
    }
}

