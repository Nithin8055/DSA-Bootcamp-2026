import java.util.Arrays;

/**
 * Simple-counter solution for LeetCode 485: Max Consecutive Ones.
 *
 * Walk through the array once, incrementing a running streak whenever we
 * see a 1, and resetting it to 0 whenever we see a 0. Track the best
 * streak seen so far.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(1) space
 *
 * Run: javac SimpleCounterMaxConsecutiveOnes.java && java SimpleCounterMaxConsecutiveOnes
 */
public class SimpleCounterMaxConsecutiveOnes {

    // ========== SIMPLE RUNNING STREAK COUNTER ==========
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

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 0, 1, 1, 1};
        System.out.println("nums1 = " + Arrays.toString(nums1));
        System.out.println("findMaxConsecutiveOnesSimple(nums1) = " + findMaxConsecutiveOnesSimple(nums1));

        int[] nums2 = {1, 0, 1, 1, 0, 1};
        System.out.println("nums2 = " + Arrays.toString(nums2));
        System.out.println("findMaxConsecutiveOnesSimple(nums2) = " + findMaxConsecutiveOnesSimple(nums2));
    }
}
