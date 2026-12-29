/**
 * LeetCode 239 - Sliding Window Maximum
 * Approach 1: Brute force (scan every window).
 *
 * Concept:
 *   There are n - k + 1 windows. For each window start, scan its k elements
 *   and keep the maximum. Simple, but each element is re-read up to k times.
 *
 * Complexity: Time O(n * k), Space O(1) extra (besides the output array)
 *
 * Run:
 *   javac BruteForceWindows.java
 *   java BruteForceWindows
 */
import java.util.Arrays;

public class BruteForceWindows {

    public static int[] maxSlidingWindow(int[] nums, int k) {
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
            System.out.println(Arrays.toString(arrays[c]) + ", k=" + ks[c]
                    + " -> " + Arrays.toString(maxSlidingWindow(arrays[c], ks[c])));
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

