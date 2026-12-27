import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 451 - Sort Characters By Frequency (HashMap + Sort Approach)
 *
 * Concept: Build a frequency map (char -> count). Collect the distinct
 * characters, sort them by frequency descending using a comparator, then
 * rebuild the result string by repeating each character according to its
 * frequency.
 *
 * Complexity: Time O(n + k log k) where k = number of distinct characters,
 * Space O(n).
 *
 * Run:
 *   javac SortCharactersByFrequencyMapSort.java
 *   java SortCharactersByFrequencyMapSort
 */
public class SortCharactersByFrequencyMapSort {

    public static String frequencySort(String s) {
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

    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));    // e's first, then t/r in some order
        System.out.println(frequencySort("cccaaa"));  // c's and a's grouped, 3 each
        System.out.println(frequencySort("Aabb"));    // b's first (freq 2), then A/a
    }
}

