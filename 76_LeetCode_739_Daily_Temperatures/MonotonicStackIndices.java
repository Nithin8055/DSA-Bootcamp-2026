/**
 * LeetCode 739 - Daily Temperatures
 * Approach 2: Monotonic decreasing stack of indices.
 *
 * Concept:
 *   Keep a stack of indices of days that are still waiting for a warmer day.
 *   Their temperatures are decreasing from bottom to top. For each day i:
 *     - while the day on top of the stack is colder than day i, pop it and set
 *       result[popped] = i - popped;
 *     - push i.
 *   Indices (not temperatures) are stored because the answer is a day count.
 *   Days left on the stack never see a warmer day and keep the answer 0.
 *
 * Complexity: Time O(n) (each index is pushed and popped at most once),
 *             Space O(n)
 *
 * Run:
 *   javac MonotonicStackIndices.java
 *   java MonotonicStackIndices
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
public class MonotonicStackIndices {
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int popped = stack.pop();
                result[popped] = i - popped;
            }
            stack.push(i);
        }
        return result;
    }    public static void main(String[] args) {
        int[][] cases = {
                {73, 74, 75, 71, 69, 72, 76, 73},
                {30, 40, 50, 60},
                {30, 60, 90},
                {90, 80, 70},
                {50}
        };
        for (int[] temperatures : cases) {
            System.out.println(Arrays.toString(temperatures)
                    + " -> " + Arrays.toString(dailyTemperatures(temperatures)));
        }
        // Expected output:
        // [73, 74, 75, 71, 69, 72, 76, 73] -> [1, 1, 4, 2, 1, 1, 0, 0]
        // [30, 40, 50, 60] -> [1, 1, 1, 0]
        // [30, 60, 90] -> [1, 1, 0]
        // [90, 80, 70] -> [0, 0, 0]
        // [50] -> [0]
    }
}
