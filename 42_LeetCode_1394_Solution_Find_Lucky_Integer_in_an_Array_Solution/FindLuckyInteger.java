import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1394 - Find Lucky Integer in an Array
 *
 * A lucky integer is an integer whose value equals its frequency in the
 * array. Return the largest lucky integer, or -1 if none exists.
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashMap frequency: build a frequency map, then track the maximum key
 *     whose frequency equals itself.
 *  2. Count array + reverse scan: since 1 <= arr[i] <= 500, use a fixed
 *     array indexed by value, then scan from 500 down to 1, returning the
 *     first match immediately (guaranteed to be the largest).
 *
 * Complexity:
 *   Approach 1 - Time O(n), Space O(n)
 *   Approach 2 - Time O(n + k) where k = 500 (fixed), Space O(k)
 *
 * Run:
 *   javac FindLuckyInteger.java
 *   java FindLuckyInteger
 */
public class FindLuckyInteger {

    public static int findLuckyHashMap(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        int res = -1;
        for (int key : freq.keySet()) {
            if (freq.get(key) == key) {
                res = Math.max(res, key);
            }
        }
        return res;
    }

    public static int findLuckyCountArray(int[] arr) {
        int[] count = new int[501]; // 1 <= arr[i] <= 500
        for (int x : arr) {
            count[x]++;
        }
        for (int i = count.length - 1; i > 0; i--) {
            if (count[i] == i) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] tests = {
                {2, 2, 3, 4},
                {1, 2, 2, 3, 3, 3},
                {2, 2, 2, 3, 3}
        };
        for (int[] arr : tests) {
            int viaMap = findLuckyHashMap(arr);
            int viaArray = findLuckyCountArray(arr);
            assert viaMap == viaArray : "Mismatch between approaches!";
            System.out.println(viaMap);
        }
    }
}

