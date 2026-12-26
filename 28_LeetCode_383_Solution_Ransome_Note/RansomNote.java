/**
 * LeetCode 383: Ransom Note.
 *
 * Given two strings ransomNote and magazine, return true if ransomNote can
 * be constructed using the letters from magazine, and false otherwise.
 * Each letter in magazine can only be used once.
 *
 * Example:
 *   ransomNote = "a",  magazine = "b"   -> false
 *   ransomNote = "aa", magazine = "ab"  -> false (only one 'a' available)
 *   ransomNote = "aa", magazine = "aab" -> true
 *
 * Core idea: ransomNote can be built if, for EVERY letter, its count in
 * ransomNote is <= its count in magazine.
 *
 * Two approaches are shown - both O(n + m) time:
 *
 *   1) HashMap (canConstructMap):
 *      Count every letter of ransomNote in a Map<Character, Integer>.
 *      Then walk through magazine and decrement the matching count.
 *      Finally, if any count is still positive, magazine ran out of that
 *      letter -> false.
 *
 *   2) Fixed-size int[26] (canConstructArray) - the approach from the video:
 *      Index i represents letter ('a' + i). Increment arr[c - 'a'] for each
 *      letter in ransomNote, then decrement for each letter in magazine.
 *      Afterwards every slot is <= 0 exactly when magazine covers
 *      ransomNote. If any slot is still positive, return false.
 *
 * BEST/AVERAGE/WORST CASE: O(n + m) time, where n = ransomNote.length()
 * and m = magazine.length() (plus an O(26) final scan). O(1) space - at
 * most 26 distinct lowercase letters are ever tracked.
 *
 * Run: javac RansomNote.java && java RansomNote
 */
import java.util.HashMap;
import java.util.Map;

public class RansomNote {

    // ========== APPROACH 1: HASHMAP ==========
    private static boolean canConstructMap(String ransomNote, String magazine) {
        Map<Character, Integer> count = new HashMap<>();

        for (int i = 0; i < ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < magazine.length(); i++) {
            char c = magazine.charAt(i);
            if (count.containsKey(c)) {
                count.put(c, count.get(c) - 1);
            }
        }

        for (int remaining : count.values()) {
            if (remaining > 0) {
                return false;
            }
        }

        return true;
    }

    // ========== APPROACH 2: FIXED-SIZE int[26] ==========
    private static boolean canConstructArray(String ransomNote, String magazine) {
        int[] arr = new int[26];

        for (int i = 0; i < ransomNote.length(); i++) {
            arr[ransomNote.charAt(i) - 'a']++;
        }

        for (int i = 0; i < magazine.length(); i++) {
            arr[magazine.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (arr[i] > 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String[][] tests = {
            {"a", "b"},
            {"aa", "ab"},
            {"aa", "aab"}
        };

        for (int i = 0; i < tests.length; i++) {
            String note = tests[i][0];
            String magazine = tests[i][1];
            System.out.println("ransomNote = \"" + note + "\", magazine = \"" + magazine + "\"");
            System.out.println("canConstructMap   = " + canConstructMap(note, magazine));
            System.out.println("canConstructArray = " + canConstructArray(note, magazine));
        }
    }
}

