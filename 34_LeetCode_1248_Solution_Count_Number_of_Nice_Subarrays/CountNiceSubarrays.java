import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1248 - Count Number of Nice Subarrays
 *
 * Concept: Same as Subarray Sum Equals K, but the running "prefix sum" is the
 * count of odd numbers seen so far (add num % 2). A subarray with exactly k odd
 * numbers ending here exists for every earlier prefix whose odd-count == cur - k.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac CountNiceSubarrays.java
 *   java CountNiceSubarrays
 */
public class CountNiceSubarrays {

    public static int numberOfSubarrays(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int cur = 0;
        int result = 0;
        for (int num : nums) {
            cur += num % 2;
            result += map.getOrDefault(cur - k, 0);
            map.put(cur, map.getOrDefault(cur, 0) + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3));    // 2
        System.out.println(numberOfSubarrays(new int[]{2, 4, 6}, 1));          // 0
        System.out.println(numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2)); // 16
    }
}

