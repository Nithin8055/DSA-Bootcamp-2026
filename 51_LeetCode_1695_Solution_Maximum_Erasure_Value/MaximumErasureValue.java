import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1695 - Maximum Erasure Value
 *
 * Given an array of positive integers nums, find the maximum sum of a
 * contiguous subarray whose elements are all unique ("erasing" that
 * subarray gives its score, the sum of its elements).
 *
 * Solved with a variable-size sliding window plus a HashSet, exactly like
 * Longest Substring Without Repeating Characters but tracking a sum instead
 * of a length.
 *
 * Complexity: Time O(n), Space O(m) where m = unique elements in a window.
 *
 * Run:
 *   javac MaximumErasureValue.java
 *   java MaximumErasureValue
 */
public class MaximumErasureValue {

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
        System.out.println(maximumUniqueSubarray(new int[]{4, 2, 4, 5, 6}));             // 17
        System.out.println(maximumUniqueSubarray(new int[]{5, 2, 1, 2, 5, 2, 1, 2, 5})); // 8
    }
}

