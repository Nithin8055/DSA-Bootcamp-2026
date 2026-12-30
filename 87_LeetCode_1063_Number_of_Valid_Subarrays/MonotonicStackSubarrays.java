import java.util.Stack;

/**
 * LeetCode 1063 - Number of Valid Subarrays
 * Approach 2: increasing monotonic stack of indices (next smaller element).
 *
 * Idea: the subarrays starting at index k are valid up to (but not including)
 * the next index with a strictly smaller value. So the count for k is
 * nextSmaller(k) - k. The stack holds indices whose values are in
 * non-decreasing order; when a smaller value arrives at i, every larger index
 * j on top is finished and contributes i - j. Indices left at the end have no
 * smaller element after them, so their "next smaller" is n and they
 * contribute n - j.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac MonotonicStackSubarrays.java
 *   java MonotonicStackSubarrays
 */
public class MonotonicStackSubarrays {

    public static int validSubarrays(int[] nums) {
        Stack<Integer> stack = new Stack<>(); // indices, values non-decreasing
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
            System.out.println(java.util.Arrays.toString(input) + " -> " + validSubarrays(input));
        }
        // Expected output:
        // [0, 3, 4, 1, 5] -> 11
        // [1, 4, 2, 5, 3] -> 11
        // [3, 2, 1] -> 3
        // [2, 2, 2] -> 6
        // [5] -> 1
    }
}

