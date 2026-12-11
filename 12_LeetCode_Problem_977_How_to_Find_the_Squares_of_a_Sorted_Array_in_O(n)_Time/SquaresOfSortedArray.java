import java.util.Arrays;

/**
 * LeetCode 977: Squares of a Sorted Array.
 *
 * Given an integer array nums sorted in non-decreasing order (it may
 * contain negative numbers), return an array of the squares of each
 * number, also sorted in non-decreasing order.
 *
 * Two approaches are shown:
 *   1. Square then sort - simple but costs an extra sort.  O(n log n) time
 *   2. Two pointers from both ends - no sorting needed.    O(n) time
 *
 * Run: javac SquaresOfSortedArray.java && java SquaresOfSortedArray
 */
public class SquaresOfSortedArray {

    // ========== APPROACH 1: SQUARE THEN SORT ==========
    // Square every element, then sort the result. Correct, but the sort
    // adds an O(n log n) cost that the sorted input makes unnecessary.
    // Time: O(n log n), Space: O(n) for the result array (plus sort space)
    private static int[] sortedSquaresBruteForce(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i] * nums[i];
        }
        Arrays.sort(result);
        return result;
    }

    // ========== APPROACH 2: TWO POINTERS FROM BOTH ENDS ==========
    // Because nums is sorted, the largest-magnitude values (ignoring sign)
    // sit at the two extremes; values get smaller in magnitude moving
    // toward the middle. Compare |nums[left]| and |nums[right]|, place the
    // bigger square at the back of the result array, and fill backward.
    // Time: O(n), Space: O(n) for the result array (no sorting needed)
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
        System.out.println("sortedSquaresBruteForce(nums1) = " + Arrays.toString(sortedSquaresBruteForce(nums1)));
        System.out.println("sortedSquaresTwoPointer(nums1) = " + Arrays.toString(sortedSquaresTwoPointer(nums1)));

        int[] nums2 = {-7, -3, 2, 3, 11};
        System.out.println("sortedSquaresBruteForce(nums2) = " + Arrays.toString(sortedSquaresBruteForce(nums2)));
        System.out.println("sortedSquaresTwoPointer(nums2) = " + Arrays.toString(sortedSquaresTwoPointer(nums2)));
    }
}
