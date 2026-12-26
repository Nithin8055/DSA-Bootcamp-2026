import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 560 - Subarray Sum Equals K
 *
 * Concept: Prefix sum + HashMap of prefix-sum frequencies.
 * For each running prefix sum `cur`, the number of subarrays ending here with
 * sum k equals the number of earlier prefix sums equal to (cur - k).
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac SubarraySumEqualsK.java
 *   java SubarraySumEqualsK
 */
public class SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // empty prefix: lets subarrays starting at index 0 be counted
        int cur = 0;
        int result = 0;
        for (int num : nums) {
            cur += num;
            result += map.getOrDefault(cur - k, 0);
            map.put(cur, map.getOrDefault(cur, 0) + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(subarraySum(new int[]{1, 1, 1}, 2));   // 2
        System.out.println(subarraySum(new int[]{1, 2, 3}, 3));   // 2
        System.out.println(subarraySum(new int[]{1, -1, 0}, 0));  // 3
        System.out.println(subarraySum(new int[]{1}, 0));         // 0
    }
}

