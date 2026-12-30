import java.util.Arrays;
import java.util.Stack;

/**
 * LeetCode 1063 - Number of Valid Subarrays
 * Combined demo: runs both approaches on every test case and checks that
 * they agree.
 *
 * Approaches:
 *   1. Brute force                      - Time O(n^2), Space O(1)
 *   2. Increasing monotonic stack       - Time O(n),   Space O(n)
 *
 * Run:
 *   javac ValidSubarrays.java
 *   java ValidSubarrays
 */
public class ValidSubarrays {

    public static int bruteForce(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                if (nums[i] <= nums[j]) {
                    result++;
                } else {
                    break;
                }
            }
        }
        return result;
    }

    public static int monotonicStack(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int n = nums.length;
        int result = 0;
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                result += i - stack.pop();
            }
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            result += n - stack.pop();
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] inputs = {{0, 3, 4, 1, 5}, {1, 4, 2, 5, 3}, {3, 2, 1}, {2, 2, 2}, {5}};
        for (int[] input : inputs) {
            int first = bruteForce(input);
            int second = monotonicStack(input);
            System.out.println(Arrays.toString(input) + " -> " + second
                    + " (approaches agree: " + (first == second) + ")");
        }
        // Expected output:
        // [0, 3, 4, 1, 5] -> 11 (approaches agree: true)
        // [1, 4, 2, 5, 3] -> 11 (approaches agree: true)
        // [3, 2, 1] -> 3 (approaches agree: true)
        // [2, 2, 2] -> 6 (approaches agree: true)
        // [5] -> 1 (approaches agree: true)
    }
}

