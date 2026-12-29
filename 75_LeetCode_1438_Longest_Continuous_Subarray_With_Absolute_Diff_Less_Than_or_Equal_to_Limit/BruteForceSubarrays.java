/**
 * LeetCode 1438 - Longest Continuous Subarray With Absolute Diff <= Limit
 * Approach 1: Brute force - check every subarray.
 *
 * Concept:
 *   For each start index, extend the end index while tracking the running
 *   maximum and minimum. The largest absolute difference inside a subarray is
 *   (max - min). Stop extending once max - min > limit (it can only grow).
 *
 * Complexity: Time O(n^2), Space O(1)
 *
 * Run:
 *   javac BruteForceSubarrays.java
 *   java BruteForceSubarrays
 */
import java.util.Arrays;

public class BruteForceSubarrays {

    public static int longestSubarray(int[] nums, int limit) {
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

