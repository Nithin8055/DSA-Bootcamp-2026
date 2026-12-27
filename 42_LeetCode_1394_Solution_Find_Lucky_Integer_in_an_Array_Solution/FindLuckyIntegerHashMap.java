import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1394 - Find Lucky Integer in an Array (HashMap Frequency Approach)
 *
 * Concept: Build a frequency map (value -> count) in one pass over arr.
 * Then scan the map's keys; whenever a key's frequency equals the key
 * itself, it's a lucky integer candidate. Track the maximum candidate seen
 * and return it, or -1 if none qualify.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac FindLuckyIntegerHashMap.java
 *   java FindLuckyIntegerHashMap
 */
public class FindLuckyIntegerHashMap {

    public static int findLucky(int[] arr) {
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

    public static void main(String[] args) {
        System.out.println(findLucky(new int[]{2, 2, 3, 4}));             // 2
        System.out.println(findLucky(new int[]{1, 2, 2, 3, 3, 3}));       // 3
        System.out.println(findLucky(new int[]{2, 2, 2, 3, 3}));          // -1
    }
}

