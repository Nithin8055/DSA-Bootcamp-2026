import java.util.Arrays;

/**
 * Sliding-window solution for LeetCode 485: Max Consecutive Ones.
 *
 * Demonstrates the generic sliding-window template: maintain a window
 * [left, right] and some running value for it (here, windowSum = count
 * of 1s in the window). A window of all 1s satisfies the condition
 * (right - left + 1) == windowSum. While that condition fails (meaning a
 * 0 is inside the window), shrink the window from the left until it's
 * satisfied again, then update the answer with the current window size.
 *
 * This is more machinery than the problem strictly needs (see
 * SimpleCounterMaxConsecutiveOnes.java for the direct one-pass solution),
 * but it's the same template used for harder subarray/substring problems,
 * so it's worth practicing here.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - left and right pointers each move
 * forward at most n times in total across the whole run (amortized O(n),
 * not O(n^2) despite the nested loop). O(1) space.
 *
 * Run: javac SlidingWindowMaxConsecutiveOnes.java && java SlidingWindowMaxConsecutiveOnes
 */
public class SlidingWindowMaxConsecutiveOnes {

    // ========== SLIDING WINDOW (GENERIC TEMPLATE) ==========
    private static int findMaxConsecutiveOnesSlidingWindow(int[] nums) {
        int left = 0;
        int windowSum = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];

            while ((right - left + 1) != windowSum) {
                windowSum -= nums[left];
                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 0, 1, 1, 1};
        System.out.println("nums1 = " + Arrays.toString(nums1));
        System.out.println("findMaxConsecutiveOnesSlidingWindow(nums1) = " + findMaxConsecutiveOnesSlidingWindow(nums1));

        int[] nums2 = {1, 0, 1, 1, 0, 1};
        System.out.println("nums2 = " + Arrays.toString(nums2));
        System.out.println("findMaxConsecutiveOnesSlidingWindow(nums2) = " + findMaxConsecutiveOnesSlidingWindow(nums2));
    }
}
