import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 219 - Contains Duplicate II
 *
 * Given an integer array nums and an integer k, return true if there are
 * two distinct indices i and j such that nums[i] == nums[j] and
 * |i - j| <= k.
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashMap tracking the latest index of each value (O(n) time, O(n) space)
 *  2. Sliding window HashSet of fixed size k (O(n) time, O(min(n, k)) space)
 *
 * Run:
 *   javac ContainsDuplicateII.java
 *   java ContainsDuplicateII
 */
public class ContainsDuplicateII {

    public static boolean containsNearbyDuplicateHashMap(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) {
                return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }

    public static boolean containsNearbyDuplicateSlidingWindow(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
            if (set.size() > k) {
                set.remove(nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] numsList = {{1, 2, 3, 1}, {1, 0, 1, 1}, {1, 2, 3, 1, 2, 3}};
        int[] ks = {3, 1, 2};

        for (int i = 0; i < numsList.length; i++) {
            boolean viaMap = containsNearbyDuplicateHashMap(numsList[i], ks[i]);
            boolean viaWindow = containsNearbyDuplicateSlidingWindow(numsList[i], ks[i]);
            assert viaMap == viaWindow : "Mismatch between approaches!";
            System.out.println(viaMap);
        }
    }
}

