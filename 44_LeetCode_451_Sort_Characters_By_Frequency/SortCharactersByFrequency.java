import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 451 - Sort Characters By Frequency
 *
 * Given a string s, sort it in decreasing order based on the frequency of
 * the characters, and return the sorted string. Ties (equal frequencies)
 * may appear in any relative order.
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashMap + Sort: build a frequency map, sort distinct characters by
 *     frequency descending, then rebuild the string.
 *  2. Bucket Sort: use the frequency itself as an array index (bounded by
 *     the string length), then scan buckets from highest frequency to
 *     lowest - no comparison-based sorting needed.
 *
 * Complexity:
 *   Approach 1 - Time O(n + k log k), Space O(n)
 *   Approach 2 - Time O(n), Space O(n)
 *
 * Run:
 *   javac SortCharactersByFrequency.java
 *   java SortCharactersByFrequency
 */
public class SortCharactersByFrequency {

    public static String frequencySortMapSort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        List<Character> chars = new ArrayList<>(map.keySet());
        chars.sort((a, b) -> map.get(b) - map.get(a)); // descending by frequency

        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            for (int i = 0; i < map.get(c); i++) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    public static String frequencySortBucketSort(String s) {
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
        String[] tests = {"tree", "cccaaa", "Aabb"};
        for (String s : tests) {
            // Both approaches are valid; frequency-tied characters may be
            // ordered differently between them, so each is printed in turn.
            System.out.println(frequencySortMapSort(s) + "  (map+sort)");
            System.out.println(frequencySortBucketSort(s) + "  (bucket sort)");
        }
    }
}

