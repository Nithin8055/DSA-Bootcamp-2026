/**
 * LeetCode 1438 - Longest Continuous Subarray With Absolute Diff <= Limit
 * Combined demo: runs the brute force and the two-deque sliding window on every
 * test case and checks that they agree.
 *
 * Approaches:
 *   1. Brute force                  - Time O(n^2), Space O(1)
 *   2. Sliding window + two deques  - Time O(n),   Space O(n)
 *
 * Run:
 *   javac LongestSubarrayLimit.java
 *   java LongestSubarrayLimit
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LongestSubarrayLimit {

    public static int bruteForce(int[] nums, int limit) {
        int best = 0;
        for (int start = 0; start < nums.length; start++) {
            int max = nums[start];
            int min = nums[start];
            for (int end = start; end < nums.length; end++) {
                max = Math.max(max, nums[end]);
                min = Math.min(min, nums[end]);
                if (max - min > limit) {
                    break;
                }
                best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }

    public static int twoDeques(int[] nums, int limit) {
        Deque<Integer> minDeque = new ArrayDeque<>();
        Deque<Integer> maxDeque = new ArrayDeque<>();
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
            int slow = bruteForce(arrays[c], limits[c]);
            int fast = twoDeques(arrays[c], limits[c]);
            System.out.println(Arrays.toString(arrays[c]) + ", limit=" + limits[c]
                    + " -> " + fast + " (approaches agree: " + (slow == fast) + ")");
        }
        // Expected output:
        // [8, 2, 4, 7], limit=4 -> 2 (approaches agree: true)
        // [10, 1, 2, 4, 7, 2], limit=5 -> 4 (approaches agree: true)
        // [4, 2, 2, 2, 4, 4, 2, 2], limit=0 -> 3 (approaches agree: true)
        // [5], limit=0 -> 1 (approaches agree: true)
        // [1, 5, 6, 7, 8, 10, 6, 5, 6], limit=4 -> 5 (approaches agree: true)
    }
}

