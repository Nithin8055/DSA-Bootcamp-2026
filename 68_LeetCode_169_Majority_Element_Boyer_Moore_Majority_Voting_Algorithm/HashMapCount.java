/**
 * LeetCode 169 - Majority Element
 * Approach 1: HashMap frequency count.
 *
 * Concept:
 *   Count every value, then return the value whose count is greater than n / 2
 *   (integer division). The problem guarantees such an element exists.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac HashMapCount.java
 *   java HashMapCount
 */
import java.util.HashMap;
import java.util.Map;

public class HashMapCount {

    public static int majorityElement(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        int half = nums.length / 2;

        for (int value : nums) {
            int updated = counts.getOrDefault(value, 0) + 1;
            if (updated > half) {
                return value;
            }
            counts.put(value, updated);
        }
        return -1; // unreachable: a majority element always exists
    }

    public static void main(String[] args) {
        int[][] tests = {
                {3, 2, 3},
                {2, 2, 1, 1, 1, 2, 2},
                {1},
                {6, 5, 5},
                {10, 9, 9, 9, 10},
                {1, 2, 3, 3, 3}
        };
        for (int[] nums : tests) {
            System.out.println(majorityElement(nums));
        }
        // Expected output:
        // 3
        // 2
        // 1
        // 5
        // 9
        // 3
    }
}

