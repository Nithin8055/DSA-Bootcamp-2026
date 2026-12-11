import java.util.Arrays;
import java.util.List;

/**
 * Brute-force solution for LeetCode 2824: Count Pairs Whose Sum is Less
 * than Target.
 *
 * Checks every pair (i, j) with i < j directly, without sorting first.
 *
 * BEST/AVERAGE/WORST CASE: O(n^2) time, O(1) space
 *
 * Run: javac BruteForceCountPairs.java && java BruteForceCountPairs
 */
public class BruteForceCountPairs {

    // ========== BRUTE FORCE ==========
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

    public static void main(String[] args) {
        List<Integer> nums1 = Arrays.asList(-1, 1, 2, 3, 1);
        System.out.println("countPairsBruteForce(nums1, 2) = " + countPairsBruteForce(nums1, 2));

        List<Integer> nums2 = Arrays.asList(-6, 2, 5, -2, -7, -1, 3);
        System.out.println("countPairsBruteForce(nums2, -2) = " + countPairsBruteForce(nums2, -2));
    }
}
