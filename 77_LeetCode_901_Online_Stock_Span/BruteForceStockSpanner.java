/**
 * LeetCode 901 - Online Stock Span
 * Approach 1: Brute force - keep every price and count backwards on each call.
 *
 * Concept:
 *   Store all prices seen so far. For each new price, walk backwards from the
 *   latest day while the stored price is less than or equal to the new price.
 *   The number of days walked (including today) is the span.
 *
 * Complexity: Time O(n) per call (O(n^2) for n calls), Space O(n)
 *
 * Run:
 *   javac BruteForceStockSpanner.java
 *   java BruteForceStockSpanner
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BruteForceStockSpanner {

    private final List<Integer> prices = new ArrayList<>();

    public int next(int price) {
        prices.add(price);
        int span = 0;
        for (int i = prices.size() - 1; i >= 0 && prices.get(i) <= price; i--) {
            span++;
        }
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
            BruteForceStockSpanner spanner = new BruteForceStockSpanner();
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

