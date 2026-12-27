import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 219 - Contains Duplicate II (Sliding Window HashSet Approach)
 *
 * Concept: Maintain a HashSet representing exactly the last k elements
 * (a sliding window of fixed size k). If the current element is already in
 * the set, it must have appeared within the last k positions - a valid
 * nearby duplicate. Otherwise add it, and if the window grew past size k,
 * remove the element that just slid out (nums[i - k]).
 *
 * Complexity: Time O(n), Space O(min(n, k)).
 *
 * Run:
 *   javac ContainsDuplicateIISlidingWindow.java
 *   java ContainsDuplicateIISlidingWindow
 */
public class ContainsDuplicateIISlidingWindow {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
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
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));             // true
        System.out.println(containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));             // true
        System.out.println(containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));       // false
    }
}

