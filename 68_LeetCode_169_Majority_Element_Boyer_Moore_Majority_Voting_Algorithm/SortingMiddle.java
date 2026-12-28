/**
 * LeetCode 169 - Majority Element
 * Approach 2: Sort and take the middle element.
 *
 * Concept:
 *   The majority element occupies more than half of the array, so after
 *   sorting it must cover the middle index n / 2.
 *   (This demo sorts a copy so the caller's array is left untouched.)
 *
 * Complexity: Time O(n log n), Space O(1) extra if sorting in place
 *
 * Run:
 *   javac SortingMiddle.java
 *   java SortingMiddle
 */
import java.util.Arrays;

public class SortingMiddle {

    public static int majorityElement(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        return sorted[sorted.length / 2];
    }

    public static void main(String[] args) {
        int[][] tests = {
                {3, 2, 3},
                {2, 2, 1, 1, 1, 2, 2},
                {1},
                {6, 5, 5},
                {10, 9, 9, 9, 10},
                {1, 2, 3, 3, 3}
        };
        for (int[] nums : tests) {
            System.out.println(majorityElement(nums));
        }
        // Expected output:
        // 3
        // 2
        // 1
        // 5
        // 9
        // 3
    }
}

