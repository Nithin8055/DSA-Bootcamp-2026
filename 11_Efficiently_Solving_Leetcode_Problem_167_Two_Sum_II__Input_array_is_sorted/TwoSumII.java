import java.util.Arrays;

/**
 * LeetCode 167: Two Sum II - Input Array Is Sorted.
 *
 * Given a 1-indexed array of integers numbers sorted in non-decreasing
 * order, find two numbers that add up to a specific target. Return the
 * indices (1-indexed) as an array of size two. Exactly one solution always
 * exists, and the same element may not be used twice.
 *
 * Because the array is already sorted, a two-pointer scan replaces the
 * hash-map approach used for the unsorted "Two Sum" problem (LeetCode 1):
 *   - left starts at the beginning, right starts at the end.
 *   - If the pair sum is too small, left needs a bigger value: left++.
 *   - If the pair sum is too large, right needs a smaller value: right--.
 *   - If the pair sum matches the target, return the indices (1-indexed).
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(1) extra space
 *
 * Run: javac TwoSumII.java && java TwoSumII
 */
public class TwoSumII {

    // ========== TWO-POINTER SOLUTION ==========
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[] { left + 1, right + 1 }; // 1-indexed
            } else if (sum < target) {
                left++;  // need a bigger sum, move the smaller side up
            } else {
                right--; // need a smaller sum, move the larger side down
            }
        }

        // Unreachable per the problem's guarantee of exactly one solution,
        // but required so the method always returns a value.
        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(twoSum(new int[] {2, 3, 4}, 6)));
        System.out.println(Arrays.toString(twoSum(new int[] {-1, 0}, -1)));
    }
}
