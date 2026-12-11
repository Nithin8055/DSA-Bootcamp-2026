import java.util.Arrays;

/**
 * Brute-force solution for LeetCode 977: Squares of a Sorted Array.
 *
 * Squares every element, then sorts the result. Correct but costs an
 * extra O(n log n) sort that is unnecessary once the input's sorted order
 * is exploited (see TwoPointerSortedSquares.java).
 *
 * BEST/AVERAGE/WORST CASE: O(n log n) time, O(n) space
 *
 * Run: javac BruteForceSortedSquares.java && java BruteForceSortedSquares
 */
public class BruteForceSortedSquares {

    // ========== SQUARE THEN SORT ==========
    private static int[] sortedSquaresBruteForce(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i] * nums[i];
        }
        Arrays.sort(result);
        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {-4, -1, 0, 3, 10};
        System.out.println("sortedSquaresBruteForce(nums1) = " + Arrays.toString(sortedSquaresBruteForce(nums1)));

        int[] nums2 = {-7, -3, 2, 3, 11};
        System.out.println("sortedSquaresBruteForce(nums2) = " + Arrays.toString(sortedSquaresBruteForce(nums2)));
    }
}
