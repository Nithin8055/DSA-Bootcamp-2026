import java.util.Arrays;

/**
 * LeetCode 26: Remove Duplicates from Sorted Array.
 *
 * Given an integer array nums sorted in non-decreasing order, remove the
 * duplicates in place so each unique element appears only once. The
 * relative order of the unique elements must be kept. Return the number of
 * unique elements; the first that many positions of nums should hold them.
 *
 * Uses the two-pointer technique:
 *   - j (the "write" pointer) marks the last unique element placed so far.
 *   - i (the "read" pointer) scans every element from index 1 onward.
 *   - Whenever nums[i] differs from nums[j], a new unique element has been
 *     found: advance j and copy nums[i] into nums[j].
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(1) extra space (in place)
 *
 * Run: javac RemoveDuplicatesFromSortedArray.java && java RemoveDuplicatesFromSortedArray
 */
public class RemoveDuplicatesFromSortedArray {

    // ========== TWO-POINTER IN-PLACE DEDUPLICATION ==========
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int j = 0; // index of the last unique element placed
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[j]) {
                j++;
                nums[j] = nums[i];
            }
        }
        return j + 1; // number of unique elements
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 2};
        int k1 = removeDuplicates(nums1);
        System.out.println("k = " + k1 + ", nums = " + Arrays.toString(Arrays.copyOf(nums1, k1)));

        int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = removeDuplicates(nums2);
        System.out.println("k = " + k2 + ", nums = " + Arrays.toString(Arrays.copyOf(nums2, k2)));
    }
}
