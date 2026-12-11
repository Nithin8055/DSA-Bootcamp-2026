import java.util.Arrays;

/**
 * Two-pointer solution for LeetCode 977: Squares of a Sorted Array.
 *
 * Because nums is sorted, the largest-magnitude values (ignoring sign) sit
 * at the two extremes, and magnitudes shrink moving toward the middle.
 * Comparing |nums[left]| and |nums[right]| and placing the bigger square at
 * the back of the result array (filling backward) avoids sorting entirely.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(n) space (for the result array)
 *
 * Run: javac TwoPointerSortedSquares.java && java TwoPointerSortedSquares
 */
public class TwoPointerSortedSquares {

    // ========== TWO POINTERS FROM BOTH ENDS ==========
    private static int[] sortedSquaresTwoPointer(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0;
        int right = n - 1;

        for (int k = n - 1; k >= 0; k--) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[k] = nums[left] * nums[left];
                left++;
            } else {
                result[k] = nums[right] * nums[right];
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {-4, -1, 0, 3, 10};
        System.out.println("sortedSquaresTwoPointer(nums1) = " + Arrays.toString(sortedSquaresTwoPointer(nums1)));

        int[] nums2 = {-7, -3, 2, 3, 11};
        System.out.println("sortedSquaresTwoPointer(nums2) = " + Arrays.toString(sortedSquaresTwoPointer(nums2)));
    }
}
