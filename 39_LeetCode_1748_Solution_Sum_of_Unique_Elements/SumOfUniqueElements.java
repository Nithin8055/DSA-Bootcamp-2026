import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1748 - Sum of Unique Elements
 *
 * Given an integer array nums, return the sum of all the unique elements
 * (elements that appear exactly once).
 *
 * This file contains both approaches discussed in the guide:
 *  1. Two-pass: build a frequency map, then sum keys with frequency == 1.
 *  2. One-pass: use the map value itself as a state machine
 *     (-1 = unseen, 1 = seen once, 0 = resolved duplicate) to add and
 *     "undo" contributions while scanning nums a single time.
 *
 * Complexity: Time O(n), Space O(n) for both approaches.
 *
 * Run:
 *   javac SumOfUniqueElements.java
 *   java SumOfUniqueElements
 */
public class SumOfUniqueElements {

    public static int sumOfUniqueTwoPass(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int res = 0;
        for (int key : map.keySet()) {
            if (map.get(key) == 1) {
                res += key;
            }
        }
        return res;
    }

    public static int sumOfUniqueOnePass(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int res = 0;
        for (int i : nums) {
            int f = map.getOrDefault(i, -1);
            if (f == -1) {
                res += i;
                map.put(i, 1); // seen once
            } else if (f > 0) {
                res -= i;
                map.put(i, 0); // resolved as duplicate, ignore from now on
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] tests = {
                {1, 2, 3, 2},
                {1, 1, 0, 1, 1},
                {1, 2, 3, 4, 5},
                {1, 2, 3, 2, 6, 6, 2}
        };
        for (int[] nums : tests) {
            int twoPass = sumOfUniqueTwoPass(nums);
            int onePass = sumOfUniqueOnePass(nums);
            assert twoPass == onePass : "Mismatch between approaches!";
            System.out.println(twoPass);
        }
    }
}

