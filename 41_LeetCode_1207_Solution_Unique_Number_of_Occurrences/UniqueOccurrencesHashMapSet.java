import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 1207 - Unique Number of Occurrences (HashMap + HashSet Approach)
 *
 * Concept: Build a frequency map (value -> count) in one pass over arr.
 * Then collect the map's values into a HashSet, which automatically drops
 * duplicates. If the set's size equals the map's size, every frequency was
 * distinct; otherwise some frequency repeated.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac UniqueOccurrencesHashMapSet.java
 *   java UniqueOccurrencesHashMapSet
 */
public class UniqueOccurrencesHashMapSet {

    public static boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }

        Set<Integer> seen = new HashSet<>(freq.values());
        return seen.size() == freq.size();
    }

    public static void main(String[] args) {
        System.out.println(uniqueOccurrences(new int[]{1, 2, 2, 1, 1, 3}));                     // true
        System.out.println(uniqueOccurrences(new int[]{1, 2}));                                 // false
        System.out.println(uniqueOccurrences(new int[]{-3, 0, 1, -3, 1, 1, 1, -3, 10, 0}));      // true
    }
}

