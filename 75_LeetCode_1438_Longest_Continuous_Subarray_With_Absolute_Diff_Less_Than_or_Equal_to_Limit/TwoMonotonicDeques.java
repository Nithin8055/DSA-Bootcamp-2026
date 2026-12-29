/**
 * LeetCode 1438 - Longest Continuous Subarray With Absolute Diff <= Limit
 * Approach 2: Sliding window + two monotonic deques.
 *
 * Concept:
 *   Window = nums[left..right]. Its largest absolute difference is max - min.
 *     - maxDeque: decreasing values, front = window maximum
 *     - minDeque: increasing values, front = window minimum
 *   For each right:
 *     1. Add nums[right] to both deques (pop worse values from the back first;
 *        only STRICTLY worse values are popped so duplicates are kept).
 *     2. While max - min > limit, shrink from the left: if nums[left] is the
 *        front of a deque, remove it from that deque, then left++.
 *     3. Update the answer with the window size right - left + 1.
 *
 * Complexity: Time O(n) (each value enters and leaves each deque at most once),
 *             Space O(n)
 *
 * Run:
 *   javac TwoMonotonicDeques.java
 *   java TwoMonotonicDeques
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class TwoMonotonicDeques {

    public static int longestSubarray(int[] nums, int limit) {
        Deque<Integer> minDeque = new ArrayDeque<>(); // increasing, front = min
        Deque<Integer> maxDeque = new ArrayDeque<>(); // decreasing, front = max
        int left = 0;
        int result = 0;

        for (int right = 0; right < nums.length; right++) {
            while (!minDeque.isEmpty() && minDeque.peekLast() > nums[right]) {
                minDeque.pollLast();
            }
            minDeque.addLast(nums[right]);

            while (!maxDeque.isEmpty() && maxDeque.peekLast() < nums[right]) {
                maxDeque.pollLast();
            }
            maxDeque.addLast(nums[right]);

            while (maxDeque.peekFirst() - minDeque.peekFirst() > limit) {
                if (minDeque.peekFirst() == nums[left]) {
                    minDeque.pollFirst();
                }
                if (maxDeque.peekFirst() == nums[left]) {
                    maxDeque.pollFirst();
                }
                left++;
            }

            result = Math.max(result, right - left + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {8, 2, 4, 7},
                {10, 1, 2, 4, 7, 2},
                {4, 2, 2, 2, 4, 4, 2, 2},
                {5},
                {1, 5, 6, 7, 8, 10, 6, 5, 6}
        };
        int[] limits = {4, 5, 0, 0, 4};
        for (int c = 0; c < arrays.length; c++) {
            System.out.println(Arrays.toString(arrays[c]) + ", limit=" + limits[c]
                    + " -> " + longestSubarray(arrays[c], limits[c]));
        }
        // Expected output:
        // [8, 2, 4, 7], limit=4 -> 2
        // [10, 1, 2, 4, 7, 2], limit=5 -> 4
        // [4, 2, 2, 2, 4, 4, 2, 2], limit=0 -> 3
        // [5], limit=0 -> 1
        // [1, 5, 6, 7, 8, 10, 6, 5, 6], limit=4 -> 5
    }
}

