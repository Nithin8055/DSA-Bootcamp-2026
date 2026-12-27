import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1695 - Maximum Erasure Value (Sliding Window + HashSet)
 *
 * Concept: Find the maximum-sum contiguous subarray containing only unique
 * elements. Expand the window with a right pointer, tracking elements in a
 * HashSet and a running sum. Whenever nums[right] is already in the set (a
 * duplicate), shrink from the left - removing from both the set and the sum
 * - until the window is unique again. Update the answer after every valid
 * expansion.
 *
 * Complexity: Time O(n), Space O(m) where m = unique elements in a window.
 *
 * Run:
 *   javac MaximumErasureValueSlidingWindow.java
 *   java MaximumErasureValueSlidingWindow
 */
public class MaximumErasureValueSlidingWindow {

    public static int maximumUniqueSubarray(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int left = 0;
        int sum = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {
            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
            set.add(nums[right]);
            sum += nums[right];
            answer = Math.max(answer, sum);
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(maximumUniqueSubarray(new int[]{4, 2, 4, 5, 6}));                   // 17
        System.out.println(maximumUniqueSubarray(new int[]{5, 2, 1, 2, 5, 2, 1, 2, 5}));       // 8
    }
}

