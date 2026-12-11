import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Sort + two-pointer solution for LeetCode 2824: Count Pairs Whose Sum is
 * Less than Target.
 *
 * After sorting, use two pointers l (left) and r (right). If
 * sorted[l] + sorted[r] < target, then every index between l and r also
 * satisfies the condition when paired with l (because the list is sorted
 * ascending), so (r - l) pairs are counted at once and l moves forward.
 * Otherwise the sum is too large, so r moves backward.
 *
 * BEST/AVERAGE/WORST CASE: O(n log n) time (dominated by the sort),
 * O(1) extra space (ignoring the space used internally by the sort).
 *
 * Run: javac TwoPointerCountPairs.java && java TwoPointerCountPairs
 */
public class TwoPointerCountPairs {

    // ========== SORT + TWO POINTERS ==========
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
        System.out.println("countPairsTwoPointer(nums1, 2) = " + countPairsTwoPointer(nums1, 2));

        List<Integer> nums2 = Arrays.asList(-6, 2, 5, -2, -7, -1, 3);
        System.out.println("countPairsTwoPointer(nums2, -2) = " + countPairsTwoPointer(nums2, -2));
    }
}
