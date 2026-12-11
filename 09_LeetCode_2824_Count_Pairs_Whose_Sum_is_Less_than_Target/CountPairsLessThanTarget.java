import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 2824: Count Pairs Whose Sum is Less than Target.
 *
 * Given a list of integers nums and an integer target, count the number of
 * pairs (i, j) with i < j such that nums.get(i) + nums.get(j) < target.
 *
 * Two approaches are shown:
 *   1. Brute force - check every pair.               O(n^2) time, O(1) space
 *   2. Sort + two pointers - skip pairs in bulk.      O(n log n) time, O(1) extra space
 *
 * Run: javac CountPairsLessThanTarget.java && java CountPairsLessThanTarget
 */
public class CountPairsLessThanTarget {

    // ========== APPROACH 1: BRUTE FORCE ==========
    // Check every pair (i, j) with i < j. Works on an unsorted list.
    // Time: O(n^2), Space: O(1)
    private static int countPairsBruteForce(List<Integer> nums, int target) {
        int result = 0;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) < target) {
                    result++;
                }
            }
        }
        return result;
    }

    // ========== APPROACH 2: SORT + TWO POINTERS ==========
    // Sort first, then use two pointers from both ends.
    // If nums[l] + nums[r] < target, every index between l and r also
    // satisfies the condition when paired with l (since the list is sorted
    // ascending), so add (r - l) pairs at once and move l forward.
    // Otherwise the pair is too large, so move r backward.
    // Time: O(n log n) for the sort, O(n) for the two-pointer scan.
    // Space: O(1) extra (ignoring the space used by the sort itself).
    private static int countPairsTwoPointer(List<Integer> nums, int target) {
        List<Integer> sorted = new ArrayList<>(nums);
        sorted.sort((a, b) -> a - b);

        int l = 0;
        int r = sorted.size() - 1;
        int count = 0;
        while (l < r) {
            if (sorted.get(l) + sorted.get(r) < target) {
                count += r - l;   // every index between l and r pairs with l
                l++;
            } else {
                r--;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        List<Integer> nums1 = Arrays.asList(-1, 1, 2, 3, 1);
        int target1 = 2;
        System.out.println("countPairsBruteForce(nums1, 2) = " + countPairsBruteForce(nums1, target1));
        System.out.println("countPairsTwoPointer(nums1, 2) = " + countPairsTwoPointer(nums1, target1));

        List<Integer> nums2 = Arrays.asList(-6, 2, 5, -2, -7, -1, 3);
        int target2 = -2;
        System.out.println("countPairsBruteForce(nums2, -2) = " + countPairsBruteForce(nums2, target2));
        System.out.println("countPairsTwoPointer(nums2, -2) = " + countPairsTwoPointer(nums2, target2));
    }
}
