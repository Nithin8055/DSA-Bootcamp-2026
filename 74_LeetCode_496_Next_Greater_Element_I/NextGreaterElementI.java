/**
 * LeetCode 496 - Next Greater Element I
 * Combined demo: runs all three approaches on every test case and checks that
 * they agree.
 *
 * Approaches:
 *   1. Brute force            - Time O(n * m), Space O(1) extra
 *   2. Index map + scan       - Time O(n * m), Space O(m)
 *   3. Monotonic stack + map  - Time O(n + m), Space O(m)
 *
 * Run:
 *   javac NextGreaterElementI.java
 *   java NextGreaterElementI
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class NextGreaterElementI {

    public static int[] bruteForce(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        Arrays.fill(result, -1);
        for (int i = 0; i < nums1.length; i++) {
            boolean found = false;
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    found = true;
                }
                if (found && nums2[j] > nums1[i]) {
                    result[i] = nums2[j];
                    break;
                }
            }
        }
        return result;
    }

    public static int[] indexMapSearch(int[] nums1, int[] nums2) {
        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < nums2.length; i++) {
            indexOf.put(nums2[i], i);
        }
        int[] result = new int[nums1.length];
        Arrays.fill(result, -1);
        for (int i = 0; i < nums1.length; i++) {
            for (int j = indexOf.get(nums1[i]) + 1; j < nums2.length; j++) {
                if (nums2[j] > nums1[i]) {
                    result[i] = nums2[j];
                    break;
                }
            }
        }
        return result;
    }

    public static int[] monotonicStack(int[] nums1, int[] nums2) {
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
            int[] a = bruteForce(first[c], second[c]);
            int[] b = indexMapSearch(first[c], second[c]);
            int[] d = monotonicStack(first[c], second[c]);
            boolean same = Arrays.equals(a, b) && Arrays.equals(b, d);
            System.out.println(Arrays.toString(first[c]) + " in " + Arrays.toString(second[c])
                    + " -> " + Arrays.toString(d) + " (all approaches agree: " + same + ")");
        }
        // Expected output:
        // [4, 1, 2] in [1, 3, 4, 2] -> [-1, 3, -1] (all approaches agree: true)
        // [2, 4] in [1, 2, 3, 4] -> [3, -1] (all approaches agree: true)
        // [3, 4, 5] in [3, 1, 4, 2, 5, 7] -> [4, 5, 7] (all approaches agree: true)
        // [1, 3, 5, 2, 4] in [6, 5, 4, 3, 2, 1, 7] -> [7, 7, 7, 7, 7] (all approaches agree: true)
    }
}

