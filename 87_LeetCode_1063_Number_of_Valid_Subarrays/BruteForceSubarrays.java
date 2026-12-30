/**
 * LeetCode 1063 - Number of Valid Subarrays
 * Approach 1: brute force.
 *
 * Idea: a subarray is valid when its first element is not larger than any
 * other element. For every start index i, extend j to the right and count
 * every subarray nums[i..j]; stop as soon as nums[j] < nums[i], because every
 * longer subarray contains that smaller element too.
 *
 * Complexity: Time O(n^2), Space O(1)
 *
 * Run:
 *   javac BruteForceSubarrays.java
 *   java BruteForceSubarrays
 */
public class BruteForceSubarrays {

    public static int validSubarrays(int[] nums) {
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

