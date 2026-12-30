import java.util.Arrays;

/**
 * LeetCode 2006 - Count Number of Pairs With Absolute Difference K
 * Approach 1: Brute force with two loops.
 *
 * Concept:
 *   Check every pair (i, j) with i < j and count those whose absolute
 *   difference equals k.
 *
 * Complexity: Time O(n^2), Space O(1)
 *
 * Run:
 *   javac BruteForce.java
 *   java BruteForce
 */
public class BruteForce {

    public static int countKDifference(int[] nums, int k) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (Math.abs(nums[i] - nums[j]) == k) {
                    result++;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {1, 2, 2, 1},
                {1, 3},
                {3, 2, 1, 5, 4},
                {3, 1, 3, 1},
                {1, 100}
        };
        int[] ks = {1, 3, 2, 2, 99};
        for (int t = 0; t < arrays.length; t++) {
            System.out.println(Arrays.toString(arrays[t]) + ", k=" + ks[t] + " -> " + countKDifference(arrays[t], ks[t]));
        }
        // Expected output:
        // [1, 2, 2, 1], k=1 -> 4
        // [1, 3], k=3 -> 0
        // [3, 2, 1, 5, 4], k=2 -> 3
        // [3, 1, 3, 1], k=2 -> 4
        // [1, 100], k=99 -> 1
    }
}
