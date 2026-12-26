/**
 * LeetCode 1832: Check if the Sentence Is Pangram.
 *
 * A pangram is a sentence where every letter of the English alphabet
 * appears at least once. Given a string sentence containing only
 * lowercase English letters, return true if sentence is a pangram, or
 * false otherwise.
 *
 * Example:
 *   sentence = "thequickbrownfoxjumpsoverthelazydog" -> true
 *   sentence = "leetcode" -> false
 *
 * Two approaches are shown below - both O(n) time, O(1) space:
 *
 *   1) HashSet of seen letters (isPangramSet):
 *      Add every character of sentence into a Set<Character>. Since a
 *      Set stores only unique values, after the whole sentence has been
 *      traversed, the set's size tells us exactly how many DISTINCT
 *      letters appeared. If that size equals 26, every letter from 'a'
 *      to 'z' showed up at least once - it's a pangram.
 *
 *   2) Fixed-size boolean array (isPangramArray):
 *      Instead of a general-purpose Set, use a boolean[26] array where
 *      index i represents whether letter ('a' + i) has been seen. For
 *      each character c in sentence, mark arr[c - 'a'] = true (the
 *      expression c - 'a' converts the letter directly into its 0-25
 *      alphabet position, e.g. 'a'-'a'=0, 'b'-'a'=1, ..., 'z'-'a'=25).
 *      After the loop, scan the array: if every single position is
 *      true, every letter appeared at least once - it's a pangram. The
 *      moment any position is still false, return false immediately.
 *
 *      This avoids the overhead of a general hash-based Set entirely -
 *      a plain fixed-size array is enough, since the "alphabet" being
 *      tracked is already a small, constant-size set of 26 possible
 *      values.
 *
 * BEST/AVERAGE/WORST CASE (both approaches): O(n) time, where
 * n = sentence.length() - one pass to mark/insert every character, plus
 * a final O(26) = O(1) check. O(1) space - a Set of lowercase English
 * letters can never exceed 26 entries, and the boolean array is a fixed
 * size of 26 regardless of how long sentence is.
 *
 * Run: javac CheckIfPangram.java && java CheckIfPangram
 */
import java.util.HashSet;
import java.util.Set;

public class CheckIfPangram {

    // ========== APPROACH 1: HASHSET OF SEEN LETTERS ==========
    private static boolean isPangramSet(String sentence) {
        Set<Character> seen = new HashSet<>();

        for (int i = 0; i < sentence.length(); i++) {
            seen.add(sentence.charAt(i));
        }

        return seen.size() == 26;
    }

    // ========== APPROACH 2: FIXED-SIZE BOOLEAN ARRAY ==========
    private static boolean isPangramArray(String sentence) {
        boolean[] seen = new boolean[26];

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            seen[c - 'a'] = true;
        }

        for (int i = 0; i < 26; i++) {
            if (!seen[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println("s1 = \"" + s1 + "\"");
        System.out.println("isPangramSet(s1) = " + isPangramSet(s1));
        System.out.println("isPangramArray(s1) = " + isPangramArray(s1));

        String s2 = "leetcode";
        System.out.println("s2 = \"" + s2 + "\"");
        System.out.println("isPangramSet(s2) = " + isPangramSet(s2));
        System.out.println("isPangramArray(s2) = " + isPangramArray(s2));
    }
}

