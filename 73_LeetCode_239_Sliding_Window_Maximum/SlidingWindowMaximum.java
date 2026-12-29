/**
 * LeetCode 239 - Sliding Window Maximum
 * Combined demo running both approaches on every test case.
 *
 * Concept:
 *   Brute force rescans every window; the optimal solution keeps a
 *   monotonic decreasing deque of indices so the window maximum is always at
 *   the front.
 *
 * Complexity: Brute force Time O(n * k), Space O(1) extra;
 *             Deque Time O(n), Space O(k)
 *
 * Run:
 *   javac SlidingWindowMaximum.java
 *   java SlidingWindowMaximum
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {

    /** Approach 1: scan every window. */
    public static int[] bruteForce(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        for (int start = 0; start < result.length; start++) {
            int max = nums[start];
            for (int i = start + 1; i < start + k; i++) {
                if (nums[i] > max) {
                    max = nums[i];
                }
            }
            result[start] = max;
        }
        return result;
    }

    /** Approach 2: monotonic decreasing deque of indices. */
    public static int[] monotonicDeque(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        int next = 0;

        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.addLast(i);

            if (deque.peekFirst() == i - k) {
                deque.pollFirst();
            }

            if (i >= k - 1) {
                result[next++] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {4, 3, 2, 0, 5, 9, 1, 2},
                {1, 3, -1, -3, 5, 3, 6, 7},
                {1},
                {9, 11},
                {5, 4, 3, 2, 1},
                {1, 2, 3, 4, 5},
                {-7, -8, 7, 5, 7, 1, 6, 0}
        };
        int[] ks = {3, 3, 1, 2, 3, 3, 4};
        for (int c = 0; c < arrays.length; c++) {
            int[] first = bruteForce(arrays[c], ks[c]);
            int[] second = monotonicDeque(arrays[c], ks[c]);
            System.out.println(Arrays.toString(arrays[c]) + ", k=" + ks[c]
                    + " -> " + Arrays.toString(second)
                    + (Arrays.equals(first, second) ? "" : "  (MISMATCH: " + Arrays.toString(first) + ")"));
        }
        // Expected output:
        // [4, 3, 2, 0, 5, 9, 1, 2], k=3 -> [4, 3, 5, 9, 9, 9]
        // [1, 3, -1, -3, 5, 3, 6, 7], k=3 -> [3, 3, 5, 5, 6, 7]
        // [1], k=1 -> [1]
        // [9, 11], k=2 -> [11]
        // [5, 4, 3, 2, 1], k=3 -> [5, 4, 3]
        // [1, 2, 3, 4, 5], k=3 -> [3, 4, 5]
        // [-7, -8, 7, 5, 7, 1, 6, 0], k=4 -> [7, 7, 7, 7, 7]
    }
}

