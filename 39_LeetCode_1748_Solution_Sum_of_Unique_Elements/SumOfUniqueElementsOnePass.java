import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1748 - Sum of Unique Elements (One-Pass Approach)
 *
 * Concept: Scan nums only once. The map value doubles as a tiny state
 * machine per number:
 *   -1 (absent)  -> number never seen before: add it to the result and
 *                   mark it as "seen once" (map value = 1).
 *    1 (>0)      -> number was seen exactly once before, this is now a
 *                   duplicate: undo the earlier addition (subtract it from
 *                   the result) and mark it as "resolved" (map value = 0).
 *    0           -> number was already resolved as a duplicate earlier:
 *                   ignore it completely.
 *
 * The sentinel value 0 is crucial: it is neither -1 (so it won't be
 * re-added) nor > 0 (so it won't be subtracted again) when the same
 * duplicate number appears a third, fourth, ... time.
 *
 * Complexity: Time O(n) (single loop), Space O(n).
 *
 * Run:
 *   javac SumOfUniqueElementsOnePass.java
 *   java SumOfUniqueElementsOnePass
 */
public class SumOfUniqueElementsOnePass {

    public static int sumOfUnique(int[] nums) {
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
        System.out.println(sumOfUnique(new int[]{1, 2, 3, 2}));             // 4
        System.out.println(sumOfUnique(new int[]{1, 1, 0, 1, 1}));          // 0
        System.out.println(sumOfUnique(new int[]{1, 2, 3, 4, 5}));          // 15
        System.out.println(sumOfUnique(new int[]{1, 2, 3, 2, 6, 6, 2}));    // 4
    }
}

