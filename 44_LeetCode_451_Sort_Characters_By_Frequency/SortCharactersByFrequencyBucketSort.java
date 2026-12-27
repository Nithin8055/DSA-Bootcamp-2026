import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 451 - Sort Characters By Frequency (Bucket Sort Approach)
 *
 * Concept: Since no character can occur more than s.length() times, use the
 * frequency itself as an array index. buckets[f] holds every character
 * whose frequency is exactly f. Walking the bucket array backward (from
 * the maximum possible frequency down to 1) visits characters in
 * descending-frequency order automatically, with no comparison-based sort.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac SortCharactersByFrequencyBucketSort.java
 *   java SortCharactersByFrequencyBucketSort
 */
public class SortCharactersByFrequencyBucketSort {

    @SuppressWarnings("unchecked")
    public static String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        List<Character>[] buckets = new List[s.length() + 1]; // index = frequency
        for (char c : map.keySet()) {
            int freq = map.get(c);
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(c);
        }

        StringBuilder sb = new StringBuilder();
        for (int freq = buckets.length - 1; freq > 0; freq--) {
            if (buckets[freq] == null) {
                continue;
            }
            for (char c : buckets[freq]) {
                for (int i = 0; i < freq; i++) {
                    sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));    // e's first, then t/r in some order
        System.out.println(frequencySort("cccaaa"));  // c's and a's grouped, 3 each
        System.out.println(frequencySort("Aabb"));    // b's first (freq 2), then A/a
    }
}

