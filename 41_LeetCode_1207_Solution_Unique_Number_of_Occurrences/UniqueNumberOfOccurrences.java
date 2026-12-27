import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 1207 - Unique Number of Occurrences
 *
 * Given an array of integers arr, return true if the number of occurrences
 * of each distinct value in arr is unique, or false otherwise.
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashMap + HashSet: build a frequency map, then check that the set of
 *     frequency values has the same size as the map (no duplicates).
 *  2. Offset count array + sort: shift values by +1000 into a fixed-size
 *     array, count occurrences, sort, then scan for adjacent non-zero
 *     duplicates.
 *
 * Complexity:
 *   Approach 1 - Time O(n), Space O(n)
 *   Approach 2 - Time O(n + k log k) where k = value range (2001), Space O(k)
 *
 * Run:
 *   javac UniqueNumberOfOccurrences.java
 *   java UniqueNumberOfOccurrences
 */
public class UniqueNumberOfOccurrences {

    public static boolean uniqueOccurrencesHashMap(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        Set<Integer> seen = new HashSet<>(freq.values());
        return seen.size() == freq.size();
    }

    public static boolean uniqueOccurrencesCountArray(int[] arr) {
        int[] count = new int[2001]; // covers -1000..1000 shifted by +1000
        for (int x : arr) {
            count[x + 1000]++;
        }
        Arrays.sort(count);
        for (int i = 0; i < count.length - 1; i++) {
            if (count[i] == count[i + 1] && count[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] tests = {
                {1, 2, 2, 1, 1, 3},
                {1, 2},
                {-3, 0, 1, -3, 1, 1, 1, -3, 10, 0}
        };
        for (int[] arr : tests) {
            boolean viaMap = uniqueOccurrencesHashMap(arr);
            boolean viaArray = uniqueOccurrencesCountArray(arr);
            assert viaMap == viaArray : "Mismatch between approaches!";
            System.out.println(viaMap);
        }
    }
}

