import java.util.Arrays;

/**
 * LeetCode 643: Maximum Average Subarray I.
 *
 * You are given an integer array nums consisting of n elements, and an
 * integer k. Find a contiguous subarray whose length is equal to k that
 * has the maximum average value, and return this value. Any answer with
 * a calculation error less than 10^-5 is accepted.
 *
 * Example:
 *   nums = [1,12,-5,-6,50,3], k = 4 -> 12.75000
 *   nums = [5], k = 1               -> 5.00000
 *
 * This is the simplest member of the fixed-size sliding window family
 * (see also Module 18: K Radius Subarray Averages, which uses the same
 * "build once, then slide" skeleton but writes an answer PER index
 * instead of tracking a single running maximum).
 *
 * Algorithm:
 *   1. Build the FIRST window's sum directly: nums[0..k-1].
 *   2. Track best = that first window's sum (comparing raw sums is
 *      equivalent to comparing averages, since every window has the
 *      same fixed length k - no need to divide inside the loop).
 *   3. Slide the window one step at a time for every remaining window:
 *      subtract the element leaving on the left (nums[right - k]) and
 *      add the element entering on the right (nums[right]), then update
 *      best if this window's sum is larger.
 *   4. Only at the very end divide best by k once, to produce the
 *      actual average that the problem asks for.
 *
 * Note: unlike Module 18 (where nums[i] could reach 10^5 and windows
 * could hold up to 10^5 elements), this problem's constraints keep the
 * running sum safely within int range, so no long is required here -
 * but reaching for a long defensively is never wrong if constraints are
 * ever unclear.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - the first window costs O(k), and
 * every remaining window costs O(1) (one subtraction, one addition), for
 * O(n) total, never O(n*k) from re-summing every window from scratch.
 * O(1) extra space.
 *
 * Run: javac MaximumAverageSubarrayI.java && java MaximumAverageSubarrayI
 */
public class MaximumAverageSubarrayI {

    // ========== FIXED-SIZE SLIDING WINDOW ==========
    private static double findMaxAverage(int[] nums, int k) {
        // Step 1: build the first window's sum directly.
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int best = windowSum;

        // Step 2: slide the window one step at a time for every
        // remaining window, from right = k to right = n - 1.
        for (int right = k; right < nums.length; right++) {
            windowSum += nums[right];      // element entering on the right
            windowSum -= nums[right - k];  // element leaving on the left
            best = Math.max(best, windowSum);
        }

        // Step 3: convert the best SUM into the best AVERAGE, once.
        return (double) best / k;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 12, -5, -6, 50, 3};
        int k1 = 4;
        System.out.println("nums1 = " + Arrays.toString(nums1) + ", k=" + k1);
        System.out.println("findMaxAverage(nums1, k1) = " + findMaxAverage(nums1, k1));

        int[] nums2 = {5};
        int k2 = 1;
        System.out.println("nums2 = " + Arrays.toString(nums2) + ", k=" + k2);
        System.out.println("findMaxAverage(nums2, k2) = " + findMaxAverage(nums2, k2));
    }
}
