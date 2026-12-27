import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 930 - Binary Subarrays With Sum (Prefix Sum + HashMap Approach)
 *
 * Concept: Track a running prefix sum while scanning nums left to right.
 * A subarray ending at the current index sums to goal exactly when an
 * earlier prefix sum equals (currentPrefixSum - goal). A HashMap records
 * how many times each prefix sum value has occurred so far, so this count
 * can be looked up in O(1) at every step.
 *
 * This is the same technique used for LeetCode 560 (Subarray Sum Equals K);
 * the binary array here is just a special case of that general problem.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac BinarySubarraysWithSumPrefixSum.java
 *   java BinarySubarraysWithSumPrefixSum
 */
public class BinarySubarraysWithSumPrefixSum {

    public static int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // accounts for subarrays starting at index 0

        int prefixSum = 0;
        int res = 0;
        for (int num : nums) {
            prefixSum += num;
            res += map.getOrDefault(prefixSum - goal, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2)); // 4
        System.out.println(numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0)); // 15
    }
}

