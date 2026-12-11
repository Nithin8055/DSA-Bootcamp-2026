import java.util.Arrays;

/**
 * LeetCode 487: Max Consecutive Ones II.
 *
 * Given a binary array nums, return the maximum number of consecutive 1s
 * in the array if you can flip at most one 0.
 *
 * Example:
 *   nums = [1,0,1,1,0] -> 4   (flip either 0 to connect a run of four 1s)
 *   nums = [1,0,1,1,0,1] -> 4
 *
 * Reframing the problem (same trick as the "Max Consecutive Ones"
 * video): instead of thinking about flipping, ask for the LONGEST
 * SUBARRAY that contains AT MOST ONE ZERO. Whatever single zero is in
 * that subarray can always be flipped to a 1, so its length is exactly
 * the answer. "Longest subarray satisfying some condition" is the classic
 * signal to reach for the sliding window technique.
 *
 * A window [left, right] is valid when it contains at most one 0, which -
 * since nums is binary - is equivalent to:
 *   windowSum == windowLength        (zero 0s in the window), OR
 *   windowSum == windowLength - 1    (exactly one 0 in the window)
 * where windowSum is the count of 1s currently in the window and
 * windowLength = right - left + 1.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - left and right pointers each move
 * forward at most n times in total (amortized O(n), not O(n^2)).
 * O(1) extra space.
 *
 * Run: javac MaxConsecutiveOnesII.java && java MaxConsecutiveOnesII
 */
public class MaxConsecutiveOnesII {

    // ========== SLIDING WINDOW: LONGEST SUBARRAY WITH AT MOST ONE ZERO ==========
    private static int findMaxConsecutiveOnesWithOneFlip(int[] nums) {
        int left = 0;
        int windowSum = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];
            int windowLength = right - left + 1;

            // Shrink from the left while the window has MORE than one zero,
            // i.e. while neither "zero zeros" nor "exactly one zero" holds.
            while (!(windowSum == windowLength || windowSum == windowLength - 1)) {
                windowSum -= nums[left];
                left++;
                windowLength = right - left + 1;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 0, 1, 1, 0};
        System.out.println("nums1 = " + Arrays.toString(nums1));
        System.out.println("findMaxConsecutiveOnesWithOneFlip(nums1) = " + findMaxConsecutiveOnesWithOneFlip(nums1));

        int[] nums2 = {1, 0, 1, 1, 0, 1};
        System.out.println("nums2 = " + Arrays.toString(nums2));
        System.out.println("findMaxConsecutiveOnesWithOneFlip(nums2) = " + findMaxConsecutiveOnesWithOneFlip(nums2));
    }
}
