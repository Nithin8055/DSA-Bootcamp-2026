import java.util.Arrays;

/**
 * LeetCode 2006 - Count Number of Pairs With Absolute Difference K
 * Approach 3: Frequency count array (values are 1..100).
 *
 * Concept:
 *   Values are limited to 1..100, so count[v] stores how many times v occurs.
 *   For every value i, each copy of i pairs with each copy of i + k, giving
 *   count[i] * count[i + k] pairs. Loop i while i + k <= 100 so the index
 *   stays in bounds.
 *
 * Complexity: Time O(n), Space O(1) - a fixed array of 101 slots
 *
 * Run:
 *   javac CountArray.java
 *   java CountArray
 */
public class CountArray {

    public static int countKDifference(int[] nums, int k) {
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
