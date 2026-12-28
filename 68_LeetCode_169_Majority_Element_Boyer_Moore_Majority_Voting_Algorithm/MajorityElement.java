/**
 * LeetCode 169 - Majority Element (Combined Demo)
 *
 * The majority element appears MORE than floor(n / 2) times and is guaranteed
 * to exist. Three approaches are run on the same test cases:
 *   1. HashMap count            - Time O(n),       Space O(n)
 *   2. Sort, take middle        - Time O(n log n), Space O(1) in place
 *   3. Boyer-Moore voting       - Time O(n),       Space O(1)
 *
 * Run:
 *   javac MajorityElement.java
 *   java MajorityElement
 */
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

    // ========== APPROACH 1: HASHMAP ==========
    public static int usingHashMap(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        int half = nums.length / 2;

        for (int value : nums) {
            int updated = counts.getOrDefault(value, 0) + 1;
            if (updated > half) {
                return value;
            }
            counts.put(value, updated);
        }
        return -1;
    }

    // ========== APPROACH 2: SORTING ==========
    public static int usingSorting(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        return sorted[sorted.length / 2];
    }

    // ========== APPROACH 3: BOYER-MOORE VOTING ==========
    public static int usingBoyerMoore(int[] nums) {
        int candidate = nums[0];
        int count = 0;

        for (int value : nums) {
            if (count == 0) {
                candidate = value;
            }
            if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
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
            int first = usingHashMap(nums);
            int second = usingSorting(nums);
            int third = usingBoyerMoore(nums);
            System.out.println(first);
            if (first != second || first != third) {
                System.out.println("MISMATCH: " + second + " " + third);
            }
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

