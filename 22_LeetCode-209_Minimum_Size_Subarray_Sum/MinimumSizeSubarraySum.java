/**
 * LeetCode 209: Minimum Size Subarray Sum.
 *
 * Given an array of positive integers nums and a positive integer target,
 * return the minimal length of a contiguous subarray [numsl, numsl+1, ...,
 * numsr-1, numsr] of which the sum is greater than or equal to target. If
 * there is no such subarray, return 0 instead.
 *
 * Example:
 *   nums = [2,3,1,2,4,3], target = 7 -> 2   (subarray "[4,3]" has sum 7)
 *   nums = [1,4,4],       target = 4 -> 1   (subarray "[4]" has sum >= 4)
 *   nums = [1,1,1,1,1,1,1,1], target = 11 -> 0 (sum of all elements is 8 < 11)
 *
 * Approach - variable-size sliding window (grow then shrink):
 *   Keep a running sum "window" of the current subarray nums[left..right].
 *   Expand the window one step at a time by moving "right" forward and
 *   adding nums[right] to "window". After every expansion, check whether
 *   the window is already "good enough" (window >= target). As long as it
 *   is:
 *     - Record its length (right - left + 1) if it beats the best length
 *       found so far.
 *     - Shrink the window from the left (subtract nums[left], then
 *       left++) and re-check - the window might still be good enough
 *       after removing one more element from the left, since all values
 *       are positive and removing elements can only ever make the sum
 *       smaller or equal, never larger.
 *
 *   Because every element only ever enters the window once (when "right"
 *   passes it) and leaves the window once (when "left" passes it), the
 *   total work across the whole run is O(n), even though there appear to
 *   be two nested loops.
 *
 *   The result is seeded with n + 1 (one more than the array can ever
 *   produce as a subarray length) instead of 0 - this lets a single plain
 *   Math.min(...) comparison work correctly throughout the whole run; if
 *   the seed value (n + 1) is still sitting in "result" at the end, it
 *   means the window was never "good enough" even once, so 0 is returned
 *   instead, matching the problem's "no such subarray" requirement.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - left and right each traverse the
 * array at most once in total (amortized), never O(n^2) despite the
 * nested while loop. O(1) space - only a handful of int variables are
 * used; no extra arrays or substrings are ever allocated.
 *
 * Run: javac MinimumSizeSubarraySum.java && java MinimumSizeSubarraySum
 */
public class MinimumSizeSubarraySum {

    // ========== VARIABLE-SIZE SLIDING WINDOW ==========
    private static int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int window = 0;
        int result = n + 1; // sentinel: "no good window found yet"
        int left = 0;

        for (int right = 0; right < n; right++) {
            window += nums[right];

            // Shrink from the left while the window is still "good enough".
            while (window >= target) {
                result = Math.min(result, right - left + 1);
                window -= nums[left];
                left++;
            }
        }

        // If result never got updated, no subarray reaches target -> 0.
        return result == n + 1 ? 0 : result;
    }

    public static void main(String[] args) {
        int[] nums1 = {2, 3, 1, 2, 4, 3};
        int target1 = 7;
        System.out.println("nums1 = " + java.util.Arrays.toString(nums1) + ", target1 = " + target1);
        System.out.println("minSubArrayLen(target1, nums1) = " + minSubArrayLen(target1, nums1));

        int[] nums2 = {1, 4, 4};
        int target2 = 4;
        System.out.println("nums2 = " + java.util.Arrays.toString(nums2) + ", target2 = " + target2);
        System.out.println("minSubArrayLen(target2, nums2) = " + minSubArrayLen(target2, nums2));

        int[] nums3 = {1, 1, 1, 1, 1, 1, 1, 1};
        int target3 = 11;
        System.out.println("nums3 = " + java.util.Arrays.toString(nums3) + ", target3 = " + target3);
        System.out.println("minSubArrayLen(target3, nums3) = " + minSubArrayLen(target3, nums3));

        int[] nums4 = {1, 2, 3, 4, 5};
        int target4 = 11;
        System.out.println("nums4 = " + java.util.Arrays.toString(nums4) + ", target4 = " + target4);
        System.out.println("minSubArrayLen(target4, nums4) = " + minSubArrayLen(target4, nums4));
    }
}

