/**
 * LeetCode 2342: Max Sum of a Pair With Equal Sum of Digits.
 *
 * Given an array nums of positive integers, choose two indices i != j such
 * that the sum of digits of nums[i] equals the sum of digits of nums[j].
 * Return the maximum value of nums[i] + nums[j] over all such pairs, or -1
 * if no such pair exists.
 *
 * Example:
 *   nums = [18,43,36,13,7] -> 54  (18 and 36 both have digit sum 9)
 *   nums = [10,12,19,14]   -> -1  (digit sums 1,3,10,5 are all different)
 *   nums = [4,6,10,6]      -> 12  (6 and 6 both have digit sum 6)
 *
 * Approach - HashMap from digit sum to the LARGEST number seen with it:
 *   For each number x with digit sum s:
 *     - If s is already in the map, the stored value is the best partner
 *       seen so far for this digit sum, so candidate = x + map.get(s).
 *       Update the running answer with max(answer, candidate).
 *     - Then store the larger of (existing value, x) for s, so future
 *       numbers with the same digit sum are paired with the biggest one.
 *
 * BEST/AVERAGE/WORST CASE: O(n * d) time, where d = number of digits per
 * number (at most 9-10 for int, so effectively O(n)). O(n) space in the
 * worst case for the map (digit sums are small, so in practice at most
 * ~81 distinct keys for values up to 10^9 - effectively O(1)).
 *
 * Run: javac MaxSumOfPairWithEqualDigitSum.java && java MaxSumOfPairWithEqualDigitSum
 */
import java.util.HashMap;
import java.util.Map;

public class MaxSumOfPairWithEqualDigitSum {

    // ========== HASHMAP: DIGIT SUM -> LARGEST NUMBER ==========
    private static int maximumSum(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int result = -1;

        for (int i = 0; i < nums.length; i++) {
            int sum = digitSum(nums[i]);

            if (map.containsKey(sum)) {
                result = Math.max(result, map.get(sum) + nums[i]);
                // Keep only the larger number for this digit sum.
                if (nums[i] > map.get(sum)) {
                    map.put(sum, nums[i]);
                }
            } else {
                map.put(sum, nums[i]);
            }
        }

        return result;
    }

    // Sum of the digits of n (n is positive).
    private static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums1 = {18, 43, 36, 13, 7};
        System.out.println("nums1 = " + java.util.Arrays.toString(nums1));
        System.out.println("maximumSum(nums1) = " + maximumSum(nums1));

        int[] nums2 = {10, 12, 19, 14};
        System.out.println("nums2 = " + java.util.Arrays.toString(nums2));
        System.out.println("maximumSum(nums2) = " + maximumSum(nums2));

        int[] nums3 = {4, 6, 10, 6};
        System.out.println("nums3 = " + java.util.Arrays.toString(nums3));
        System.out.println("maximumSum(nums3) = " + maximumSum(nums3));
    }
}

