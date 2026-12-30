import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 2006 - Count Number of Pairs With Absolute Difference K
 * Approach 2: One pass with a frequency HashMap.
 *
 * Concept:
 *   Walk through nums once and keep a map of how many times each value has
 *   been seen so far. For the current value x, every earlier x + k and every
 *   earlier x - k forms a valid pair, so add their counts to the result.
 *   Only then record x itself (this avoids pairing an element with itself).
 *
 * Complexity: Time O(n), Space O(n) in general
 *             (O(1) here: values are limited to 1..100)
 *
 * Run:
 *   javac HashMapSingleTraversal.java
 *   java HashMapSingleTraversal
 */
public class HashMapSingleTraversal {

    public static int countKDifference(int[] nums, int k) {
        int result = 0;
        Map<Integer, Integer> seen = new HashMap<>();
        for (int num : nums) {
            result += seen.getOrDefault(num + k, 0);
            result += seen.getOrDefault(num - k, 0);
            seen.put(num, seen.getOrDefault(num, 0) + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {1, 2, 2, 1},
                {1, 3},
                {3, 2, 1, 5, 4},
                {3, 1, 3, 1},
                {1, 100}
        };
        int[] ks = {1, 3, 2, 2, 99};
        for (int t = 0; t < arrays.length; t++) {
            System.out.println(Arrays.toString(arrays[t]) + ", k=" + ks[t] + " -> " + countKDifference(arrays[t], ks[t]));
        }
        // Expected output:
        // [1, 2, 2, 1], k=1 -> 4
        // [1, 3], k=3 -> 0
        // [3, 2, 1, 5, 4], k=2 -> 3
        // [3, 1, 3, 1], k=2 -> 4
        // [1, 100], k=99 -> 1
    }
}
