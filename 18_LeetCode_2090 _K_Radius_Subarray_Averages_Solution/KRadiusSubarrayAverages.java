import java.util.Arrays;

/**
 * LeetCode 2090: K Radius Subarray Averages.
 *
 * You are given a 0-indexed array nums of n integers and an integer k.
 * The k-radius average for a subarray of nums centered at index i with
 * radius k is the average of all elements in nums between indices i - k
 * and i + k (inclusive). If there are fewer than k elements on either
 * side of index i, the k-radius average is -1.
 *
 * Build and return a 0-indexed array avgs of length n where avgs[i] is
 * the k-radius average for the subarray centered at index i.
 *
 * Example:
 *   nums = [7,4,3,9,1,8,5,2,6], k = 3 -> [-1,-1,-1,5,4,4,-1,-1,-1]
 *   nums = [100000], k = 0           -> [100000]
 *   nums = [8], k = 100000           -> [-1]
 *
 * Reframing: every valid center i needs the sum of a FIXED-SIZE subarray
 * of length (2k + 1), centered at i. A fixed-size window whose sum must
 * be recomputed as it moves one step at a time is exactly the sliding
 * window technique - specifically the simplest variant, where the window
 * size never changes, only slides.
 *
 * Algorithm:
 *   1. If 2k + 1 > n, no index has enough neighbors on both sides, so
 *      every answer is -1 - return early.
 *   2. Fill the whole answer array with -1 first (indices without a
 *      valid k-radius window are left untouched at -1).
 *   3. Build the FIRST window's sum: indices [0, 2k], i.e. the window
 *      centered at i = k. Store its average at avgs[k].
 *   4. Slide the window one step at a time for every remaining valid
 *      center: subtract the element leaving on the left
 *      (nums[i - k - 1]) and add the element entering on the right
 *      (nums[i + k]), then store the new average at avgs[i].
 *
 * Because nums[i] can be as large as 10^5 and a window can hold up to
 * 10^5 elements, the running window sum must be stored as a long to
 * avoid integer overflow (10^5 * 10^5 = 10^10, which overflows int).
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - the window sum is updated with
 * one subtraction and one addition per slide, never recomputed from
 * scratch; left and right boundaries each move forward at most n times
 * in total. O(1) extra space besides the required output array.
 *
 * Run: javac KRadiusSubarrayAverages.java && java KRadiusSubarrayAverages
 */
public class KRadiusSubarrayAverages {

    // ========== FIXED-SIZE SLIDING WINDOW ==========
    private static int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int windowSize = 2 * k + 1;
        int[] avgs = new int[n];
        Arrays.fill(avgs, -1);

        // No index can have k elements on both sides if the window
        // itself (2k + 1) is bigger than the whole array.
        if (windowSize > n) {
            return avgs;
        }

        // Step 1: build the first window's sum - indices [0, 2k],
        // which is centered at i = k.
        long windowSum = 0;
        for (int i = 0; i < windowSize; i++) {
            windowSum += nums[i];
        }
        avgs[k] = (int) (windowSum / windowSize);

        // Step 2: slide the window one step at a time for every
        // remaining center i, from k + 1 up to n - 1 - k.
        for (int i = k + 1; i < n - k; i++) {
            windowSum -= nums[i - k - 1]; // element leaving on the left
            windowSum += nums[i + k];     // element entering on the right
            avgs[i] = (int) (windowSum / windowSize);
        }

        return avgs;
    }

    public static void main(String[] args) {
        int[] nums1 = {7, 4, 3, 9, 1, 8, 5, 2, 6};
        int k1 = 3;
        System.out.println("nums1 = " + Arrays.toString(nums1) + ", k=" + k1);
        System.out.println("getAverages(nums1, k1) = " + Arrays.toString(getAverages(nums1, k1)));

        int[] nums2 = {100000};
        int k2 = 0;
        System.out.println("nums2 = " + Arrays.toString(nums2) + ", k=" + k2);
        System.out.println("getAverages(nums2, k2) = " + Arrays.toString(getAverages(nums2, k2)));

        int[] nums3 = {8};
        int k3 = 100000;
        System.out.println("nums3 = " + Arrays.toString(nums3) + ", k=" + k3);
        System.out.println("getAverages(nums3, k3) = " + Arrays.toString(getAverages(nums3, k3)));
    }
}
