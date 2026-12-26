/**
 * LeetCode 2248: Intersection of Multiple Arrays.
 *
 * Given a 2D integer array nums where nums[i] is a non-empty array of
 * DISTINCT positive integers, return the list of integers that are present
 * in EACH array of nums, sorted in ascending order.
 *
 * Example:
 *   nums = [[3,1,2,4,5],[1,2,3,4],[3,4,5,6]] -> [3, 4]
 *   nums = [[1,2,3],[4,5,6]]                   -> []
 *
 * Approach - HashMap of occurrence counts:
 *   1) Let n = nums.length (the number of arrays).
 *   2) Walk through every number of every array and count it in a
 *      Map<Integer, Integer>. Because each individual array holds only
 *      DISTINCT values, a number's count equals the number of arrays it
 *      appears in.
 *   3) A number present in ALL arrays has count == n. Collect those keys.
 *   4) Sort the collected numbers in ascending order and return them.
 *
 * BEST/AVERAGE/WORST CASE: O(T + k log k) time, where T = total number of
 * elements across all arrays (counting pass) and k = number of values in
 * the answer (sorting pass, k <= T). O(U) space, where U = number of
 * distinct values across all arrays (worst case: every value is unique, so
 * the map holds T entries).
 *
 * Run: javac IntersectionOfMultipleArrays.java && java IntersectionOfMultipleArrays
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IntersectionOfMultipleArrays {

    // ========== HASHMAP OF OCCURRENCE COUNTS ==========
    private static List<Integer> intersection(int[][] nums) {
        int n = nums.length;
        Map<Integer, Integer> count = new HashMap<>();

        for (int[] arr : nums) {
            for (int value : arr) {
                count.put(value, count.getOrDefault(value, 0) + 1);
            }
        }

        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            if (entry.getValue() == n) {
                result.add(entry.getKey());
            }
        }

        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        int[][] nums1 = {{3, 1, 2, 4, 5}, {1, 2, 3, 4}, {3, 4, 5, 6}};
        System.out.println("nums1 = " + java.util.Arrays.deepToString(nums1));
        System.out.println("intersection(nums1) = " + intersection(nums1));

        int[][] nums2 = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("nums2 = " + java.util.Arrays.deepToString(nums2));
        System.out.println("intersection(nums2) = " + intersection(nums2));
    }
}

