import java.util.Arrays;

/**
 * LeetCode 1207 - Unique Number of Occurrences (Offset Count Array + Sort)
 *
 * Concept: arr values are bounded (typically -1000..1000), so use a plain
 * array instead of a HashMap. Shift every value by +1000 to get a valid,
 * non-negative array index, count occurrences, then sort the count array.
 * After sorting, any two distinct values sharing the same frequency become
 * adjacent (and the many unused zero slots are pushed to the front). A
 * final scan checks for an adjacent pair of equal, non-zero counts.
 *
 * Complexity: Time O(n + k log k) where k = value range (2001 here),
 * Space O(k).
 *
 * Run:
 *   javac UniqueOccurrencesCountArraySort.java
 *   java UniqueOccurrencesCountArraySort
 */
public class UniqueOccurrencesCountArraySort {

    public static boolean uniqueOccurrences(int[] arr) {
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
        System.out.println(uniqueOccurrences(new int[]{1, 2, 2, 1, 1, 3}));                     // true
        System.out.println(uniqueOccurrences(new int[]{1, 2}));                                 // false
        System.out.println(uniqueOccurrences(new int[]{-3, 0, 1, -3, 1, 1, 1, -3, 10, 0}));      // true
    }
}

