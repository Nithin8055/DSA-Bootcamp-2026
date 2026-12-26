/**
 * LeetCode 1941: Check if All Characters Have Equal Number of Occurrences.
 *
 * Given a string s, return true if s is a "good" string, or false
 * otherwise. A string s is good if all the characters that appear in s
 * have the same number of occurrences (i.e., the same frequency).
 *
 * Example:
 *   s = "abacbc" -> true   (a, b and c each appear 2 times)
 *   s = "aaabb"  -> false  (a appears 3 times, b appears 2 times)
 *
 * Approach - fixed-size frequency array:
 *   1) Use int[26] where index i counts letter ('a' + i). For every
 *      character c in s, do count[c - 'a']++.
 *   2) Scan the 26 counts, ignoring zeros (letters that never appear).
 *      The first non-zero count is remembered as the expected frequency.
 *      Every later non-zero count must equal it; otherwise return false
 *      immediately.
 *   3) If the scan finishes without a mismatch, return true.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, where n = s.length() - one pass to
 * count plus a constant 26-slot scan (O(n + 26) = O(n)). O(1) space - the
 * count array has a fixed size of 26.
 *
 * Run: javac EqualOccurrences.java && java EqualOccurrences
 */
public class EqualOccurrences {

    // ========== FIXED-SIZE FREQUENCY ARRAY ==========
    private static boolean areOccurrencesEqual(String s) {
        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        int expected = 0; // 0 means "no non-zero count seen yet"

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                if (expected == 0) {
                    expected = count[i];
                } else if (expected != count[i]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "abacbc";
        System.out.println("s1 = \"" + s1 + "\"");
        System.out.println("areOccurrencesEqual(s1) = " + areOccurrencesEqual(s1));

        String s2 = "aaabb";
        System.out.println("s2 = \"" + s2 + "\"");
        System.out.println("areOccurrencesEqual(s2) = " + areOccurrencesEqual(s2));
    }
}

