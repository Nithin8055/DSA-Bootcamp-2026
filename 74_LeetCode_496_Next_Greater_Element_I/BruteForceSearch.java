/**
 * LeetCode 496 - Next Greater Element I
 * Approach 1: Brute force (find the element in nums2, then scan to its right).
 *
 * Concept:
 *   For every value in nums1, locate it in nums2, then look at the elements to
 *   its right and take the first one that is greater. If none exists, answer -1.
 *
 * Complexity: Time O(n * m), Space O(1) extra (result array not counted)
 *
 * Run:
 *   javac BruteForceSearch.java
 *   java BruteForceSearch
 */
import java.util.Arrays;

public class BruteForceSearch {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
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


