/**
 * LeetCode 739 - Daily Temperatures
 * Approach 1: Brute force - scan forward for every day.
 *
 * Concept:
 *   For each day i, look at the following days j = i + 1, i + 2, ... and stop at
 *   the first warmer one. The answer for day i is j - i. If none exists the
 *   answer stays 0 (the default value of a new int array).
 *
 * Complexity: Time O(n^2), Space O(1) extra (result array not counted)
 *
 * Run:
 *   javac BruteForceScan.java
 *   java BruteForceScan
 */
import java.util.Arrays;
public class BruteForceScan {
    public static int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int current = temperatures[i];
            for (int j = i + 1; j < temperatures.length; j++) {
                if (temperatures[j] > current) {
                    result[i] = j - i;
                    break;
                }
            }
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
