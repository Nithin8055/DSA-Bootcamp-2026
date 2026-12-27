/**
 * LeetCode 930 - Binary Subarrays With Sum (Sliding Window / atMost Trick)
 *
 * Concept: Since nums contains only 0s and 1s (non-negative), prefix sums
 * are monotonically non-decreasing, so a classic sliding-window helper
 * atMost(k) - counting subarrays with sum <= k - can be used twice:
 *
 *     count(sum == goal) = atMost(goal) - atMost(goal - 1)
 *
 * This avoids any extra data structure, using only two pointers.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac BinarySubarraysWithSumSlidingWindow.java
 *   java BinarySubarraysWithSumSlidingWindow
 */
public class BinarySubarraysWithSumSlidingWindow {

    public static int numSubarraysWithSum(int[] nums, int goal) {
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
            res += right - left + 1; // every subarray ending at 'right' starting from left..right
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2)); // 4
        System.out.println(numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0)); // 15
    }
}

