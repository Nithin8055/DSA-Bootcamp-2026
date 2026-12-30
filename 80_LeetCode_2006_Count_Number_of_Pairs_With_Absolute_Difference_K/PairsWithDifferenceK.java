import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/**
 * LeetCode 2006 - Count Number of Pairs With Absolute Difference K
 * Combined demo: runs all approaches on every test case and checks that they
 * agree.
 *
 * Approaches:
 *   1. Brute force two loops   - Time O(n^2), Space O(1)
 *   2. HashMap single pass     - Time O(n),   Space O(n)
 *   3. Count array (1..100)    - Time O(n),   Space O(1)
 *
 * Run:
 *   javac PairsWithDifferenceK.java
 *   java PairsWithDifferenceK
 */
public class PairsWithDifferenceK {

    public static int bruteForce(int[] nums, int k) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (Math.abs(nums[i] - nums[j]) == k) {
                    result++;
                }
            }
        }
        return result;
    }

    public static int hashMap(int[] nums, int k) {
        int result = 0;
        Map<Integer, Integer> seen = new HashMap<>();
        for (int num : nums) {
            result += seen.getOrDefault(num + k, 0);
            result += seen.getOrDefault(num - k, 0);
            seen.put(num, seen.getOrDefault(num, 0) + 1);
        }
        return result;
    }

    public static int countArray(int[] nums, int k) {
        int[] count = new int[101]; // values are 1..100
        for (int num : nums) {
            count[num]++;
        }
        int result = 0;
        for (int i = 1; i + k <= 100; i++) {
            result += count[i] * count[i + k];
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
            int a = bruteForce(arrays[t], ks[t]);
            int b = hashMap(arrays[t], ks[t]);
            int c = countArray(arrays[t], ks[t]);
            System.out.println(Arrays.toString(arrays[t]) + ", k=" + ks[t] + " -> " + b
                    + " (approaches agree: " + (a == b && b == c) + ")");
        }
        // Expected output:
        // [1, 2, 2, 1], k=1 -> 4 (approaches agree: true)
        // [1, 3], k=3 -> 0 (approaches agree: true)
        // [3, 2, 1, 5, 4], k=2 -> 3 (approaches agree: true)
        // [3, 1, 3, 1], k=2 -> 4 (approaches agree: true)
        // [1, 100], k=99 -> 1 (approaches agree: true)
    }
}
