import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 930 - Binary Subarrays With Sum
 *
 * Given a binary array nums and an integer goal, return the number of
 * non-empty subarrays with a sum equal to goal.
 *
 * This file contains both approaches discussed in the guide:
 *  1. Prefix sum + HashMap: same exact-match technique as LeetCode 560
 *     (Subarray Sum Equals K) - track how many times each prefix sum has
 *     occurred, and look up prefixSum - goal at each step.
 *  2. Sliding window (atMost trick): since the array is binary / non
 *     -negative, prefix sums are monotonic, so
 *     count(sum == goal) = atMost(goal) - atMost(goal - 1).
 *
 * Complexity:
 *   Approach 1 - Time O(n), Space O(n)
 *   Approach 2 - Time O(n), Space O(1)
 *
 * Run:
 *   javac BinarySubarraysWithSum.java
 *   java BinarySubarraysWithSum
 */
public class BinarySubarraysWithSum {

    public static int numSubarraysWithSumPrefix(int[] nums, int goal) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixSum = 0;
        int res = 0;
        for (int num : nums) {
            prefixSum += num;
            res += map.getOrDefault(prefixSum - goal, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return res;
    }

    public static int numSubarraysWithSumSlidingWindow(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private static int atMost(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }
        int left = 0;
        int sum = 0;
        int res = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > k) {
                sum -= nums[left];
                left++;
            }
            res += right - left + 1;
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] numsTests = {
                {1, 0, 1, 0, 1},
                {0, 0, 0, 0, 0}
        };
        int[] goals = {2, 0};
        for (int t = 0; t < numsTests.length; t++) {
            int viaPrefix = numSubarraysWithSumPrefix(numsTests[t], goals[t]);
            int viaWindow = numSubarraysWithSumSlidingWindow(numsTests[t], goals[t]);
            assert viaPrefix == viaWindow : "Mismatch between approaches!";
            System.out.println(viaPrefix);
        }
    }
}

