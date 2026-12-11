import java.util.Arrays;

/**
 * LeetCode 485: Max Consecutive Ones.
 *
 * Given a binary array nums (containing only 0s and 1s), return the
 * maximum number of consecutive 1s in the array.
 *
 * Two approaches are shown:
 *   1. Simple counter       - track a running streak, reset on 0.  O(n)
 *   2. Sliding window        - generic left/right window template.  O(n)
 *
 * The sliding window approach is overkill for this specific problem, but
 * it demonstrates the general "expand right, shrink left while condition
 * fails" template that applies to harder subarray problems later.
 *
 * Run: javac MaxConsecutiveOnes.java && java MaxConsecutiveOnes
 */
public class MaxConsecutiveOnes {

    // ========== APPROACH 1: SIMPLE COUNTER ==========
    // Walk through the array once, incrementing a running streak whenever
    // we see a 1, and resetting it to 0 whenever we see a 0. Track the
    // best streak seen so far.
    // Time: O(n), Space: O(1)
    private static int findMaxConsecutiveOnesSimple(int[] nums) {
        int currentStreak = 0;
        int maxStreak = 0;

        for (int num : nums) {
            if (num == 1) {
                currentStreak++;
            } else {
                currentStreak = 0;
            }
            maxStreak = Math.max(maxStreak, currentStreak);
        }

        return maxStreak;
    }

    // ========== APPROACH 2: SLIDING WINDOW (GENERIC TEMPLATE) ==========
    // Maintain a window [left, right] and the sum of its elements. A
    // window of all 1s satisfies: (right - left + 1) == windowSum. While
    // that condition fails (a 0 is inside the window), shrink from the
    // left until it's satisfied again, then update the answer.
    // Time: O(n) - left and right pointers each move forward at most n
    //        times in total (amortized O(n), not O(n^2))
    // Space: O(1)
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
        System.out.println("findMaxConsecutiveOnesSimple(nums1) = " + findMaxConsecutiveOnesSimple(nums1));
        System.out.println("findMaxConsecutiveOnesSlidingWindow(nums1) = " + findMaxConsecutiveOnesSlidingWindow(nums1));

        int[] nums2 = {1, 0, 1, 1, 0, 1};
        System.out.println("nums2 = " + Arrays.toString(nums2));
        System.out.println("findMaxConsecutiveOnesSimple(nums2) = " + findMaxConsecutiveOnesSimple(nums2));
        System.out.println("findMaxConsecutiveOnesSlidingWindow(nums2) = " + findMaxConsecutiveOnesSlidingWindow(nums2));
    }
}
