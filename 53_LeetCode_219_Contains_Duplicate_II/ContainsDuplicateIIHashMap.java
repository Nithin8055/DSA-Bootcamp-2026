import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 219 - Contains Duplicate II (HashMap Approach)
 *
 * Concept: Track the latest index at which each value was seen in a map.
 * On encountering a repeat, check if the gap to its last stored index is
 * at most k. Always overwrite the stored index with the newer occurrence,
 * even when the gap check fails, so future comparisons use the closest
 * prior occurrence.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac ContainsDuplicateIIHashMap.java
 *   java ContainsDuplicateIIHashMap
 */
public class ContainsDuplicateIIHashMap {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) {
                return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));             // true
        System.out.println(containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));             // true
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));       // false
    }
}

