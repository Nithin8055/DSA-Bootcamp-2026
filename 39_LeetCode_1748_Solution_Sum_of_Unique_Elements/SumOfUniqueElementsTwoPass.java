import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1748 - Sum of Unique Elements (Two-Pass Approach)
 *
 * Concept: Build a HashMap of number -> frequency in one pass over nums,
 * then scan the map's keys in a second pass, summing every key whose
 * frequency is exactly 1.
 *
 * Complexity: Time O(n) (two separate O(n) loops), Space O(n).
 *
 * Run:
 *   javac SumOfUniqueElementsTwoPass.java
 *   java SumOfUniqueElementsTwoPass
 */
public class SumOfUniqueElementsTwoPass {

    public static int sumOfUnique(int[] nums) {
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

    public static void main(String[] args) {
        System.out.println(sumOfUnique(new int[]{1, 2, 3, 2}));       // 4
        System.out.println(sumOfUnique(new int[]{1, 1, 0, 1, 1}));    // 0
        System.out.println(sumOfUnique(new int[]{1, 2, 3, 4, 5}));    // 15
    }
}

