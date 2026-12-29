/**
 * LeetCode 739 - Daily Temperatures
 * Combined demo: runs the brute force and the monotonic stack on every test
 * case and checks that they agree.
 *
 * Approaches:
 *   1. Brute force           - Time O(n^2), Space O(1) extra
 *   2. Monotonic stack       - Time O(n),   Space O(n)
 *
 * Run:
 *   javac DailyTemperatures.java
 *   java DailyTemperatures
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
public class DailyTemperatures {
    public static int[] bruteForce(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            for (int j = i + 1; j < temperatures.length; j++) {
                if (temperatures[j] > temperatures[i]) {
                    result[i] = j - i;
                    break;
                }
            }
        }
        return result;
    }
    public static int[] monotonicStack(int[] temperatures) {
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
    }
    public static void main(String[] args) {
        int[][] cases = {
                {73, 74, 75, 71, 69, 72, 76, 73},
                {30, 40, 50, 60},
                {30, 60, 90},
                {90, 80, 70},
                {50}
        };
        for (int[] temperatures : cases) {
            int[] slow = bruteForce(temperatures);
            int[] fast = monotonicStack(temperatures);
            System.out.println(Arrays.toString(temperatures) + " -> " + Arrays.toString(fast)
                    + " (approaches agree: " + Arrays.equals(slow, fast) + ")");
        }
        // Expected output:
        // [73, 74, 75, 71, 69, 72, 76, 73] -> [1, 1, 4, 2, 1, 1, 0, 0] (approaches agree: true)
        // [30, 40, 50, 60] -> [1, 1, 1, 0] (approaches agree: true)
        // [30, 60, 90] -> [1, 1, 0] (approaches agree: true)
        // [90, 80, 70] -> [0, 0, 0] (approaches agree: true)
        // [50] -> [0] (approaches agree: true)
    }
}
