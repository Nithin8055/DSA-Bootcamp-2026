import java.util.Arrays;

/**
 * LeetCode 1004: Max Consecutive Ones III.
 *
 * Given a binary array nums and an integer k, return the maximum number
 * of consecutive 1s in the array if you can flip at most k 0s.
 *
 * Example:
 *   nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2 -> 6
 *   nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3 -> 10
 *
 * This generalizes Max Consecutive Ones II (LeetCode 487, Module 16),
 * which only allowed flipping at most ONE 0. Reframing the problem the
 * same way: find the LONGEST SUBARRAY that contains AT MOST k ZEROS.
 * Whatever zeros are in that subarray can always be flipped to 1s, so its
 * length is exactly the answer. "Longest subarray satisfying a condition"
 * is the signal to use the sliding window technique.
 *
 * A window [left, right] is valid when it contains at most k zeros. Since
 * nums is binary, "zeros in the window" = windowLength - windowSum
 * (windowSum = count of 1s). So the window is valid when:
 *   windowSum + k >= windowLength   (i.e. windowLength - windowSum <= k)
 * If that fails, the window has more than k zeros and must shrink from
 * the left until it's valid again.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - left and right pointers each move
 * forward at most n times in total (amortized O(n), not O(n^2)).
 * O(1) extra space.
 *
 * Run: javac MaxConsecutiveOnesIII.java && java MaxConsecutiveOnesIII
 */
public class MaxConsecutiveOnesIII {

    // ========== SLIDING WINDOW: LONGEST SUBARRAY WITH AT MOST k ZEROS ==========
    private static int longestOnes(int[] nums, int k) {
        int left = 0;
        int windowSum = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];
            int windowLength = right - left + 1;

            // Shrink from the left while the window has MORE than k zeros,
            // i.e. while windowSum + k < windowLength.
            while (windowSum + k < windowLength) {
                windowSum -= nums[left];
                left++;
                windowLength = right - left + 1;
            }

            answer = Math.max(answer, windowLength);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k1 = 2;
        System.out.println("nums1 = " + Arrays.toString(nums1) + ", k=" + k1);
        System.out.println("longestOnes(nums1, k1) = " + longestOnes(nums1, k1));

        int[] nums2 = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k2 = 3;
        System.out.println("nums2 = " + Arrays.toString(nums2) + ", k=" + k2);
        System.out.println("longestOnes(nums2, k2) = " + longestOnes(nums2, k2));
    }
}
