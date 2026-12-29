/**
 * LeetCode 496 - Next Greater Element I
 * Approach 2: Index map + scan (a "better" brute force).
 *
 * Concept:
 *   Store value -> index of nums2 in a HashMap so the element does not have to
 *   be searched for. Jump straight to index + 1 and scan right for the first
 *   greater value.
 *
 * Complexity: Time O(n * m) in the worst case, Space O(m) for the map
 *
 * Run:
 *   javac IndexMapSearch.java
 *   java IndexMapSearch
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class IndexMapSearch {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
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

