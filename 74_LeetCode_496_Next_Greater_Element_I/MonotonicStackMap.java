/**
 * LeetCode 496 - Next Greater Element I
 * Approach 3: Monotonic decreasing stack + HashMap.
 *
 * Concept:
 *   Walk through nums2 once. While the value on top of the stack is smaller than
 *   the current value, the current value is its next greater element: pop it and
 *   record value -> current in a map. Then push the current value. Values left
 *   on the stack have no next greater element (-1). Finally answer every
 *   nums1 value with a map lookup.
 *
 * Complexity: Time O(n + m), Space O(m)
 *
 * Run:
 *   javac MonotonicStackMap.java
 *   java MonotonicStackMap
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class MonotonicStackMap {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreater = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int value : nums2) {
            while (!stack.isEmpty() && stack.peek() < value) {
                nextGreater.put(stack.pop(), value);
            }
            stack.push(value);
        }

        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextGreater.getOrDefault(nums1[i], -1);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] first = {{4, 1, 2}, {2, 4}, {3, 4, 5}, {1, 3, 5, 2, 4}};
        int[][] second = {{1, 3, 4, 2}, {1, 2, 3, 4}, {3, 1, 4, 2, 5, 7}, {6, 5, 4, 3, 2, 1, 7}};
        for (int c = 0; c < first.length; c++) {
            System.out.println(Arrays.toString(first[c]) + " in " + Arrays.toString(second[c])
                    + " -> " + Arrays.toString(nextGreaterElement(first[c], second[c])));
        }
        // Expected output:
        // [4, 1, 2] in [1, 3, 4, 2] -> [-1, 3, -1]
        // [2, 4] in [1, 2, 3, 4] -> [3, -1]
        // [3, 4, 5] in [3, 1, 4, 2, 5, 7] -> [4, 5, 7]
        // [1, 3, 5, 2, 4] in [6, 5, 4, 3, 2, 1, 7] -> [7, 7, 7, 7, 7]
    }
}

