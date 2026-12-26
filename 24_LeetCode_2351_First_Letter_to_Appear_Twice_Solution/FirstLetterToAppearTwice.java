/**
 * LeetCode 2351: First Letter to Appear Twice.
 *
 * Given a string s consisting of lowercase English letters, return the
 * first letter to appear twice. It is guaranteed that the input will
 * have a letter that appears twice.
 *
 * Example:
 *   s = "abccbaacz" -> 'c'   (c is the first letter whose second
 *                             occurrence is reached while scanning
 *                             left to right)
 *   s = "abcdd"      -> 'd'
 *
 * Approach - HashSet of "seen" characters:
 *   Walk through the string left to right, keeping a Set<Character> of
 *   every character encountered so far. For each character:
 *     - If it's already in the set, this is the FIRST character whose
 *       second occurrence we've reached while scanning - return it
 *       immediately.
 *     - Otherwise, add it to the set and keep going.
 *
 *   A Set is the right structure here because it stores only unique
 *   values with O(1) average add/contains - exactly what's needed to
 *   answer "have I seen this character before?" in constant time per
 *   character.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, where n = s.length() - every
 * character is visited at most once, and each set add/contains check is
 * O(1) on average. O(1) space - since s contains only lowercase English
 * letters, the set can never hold more than 26 entries, regardless of
 * how long s is - a constant upper bound, not a growing one.
 *
 * Run: javac FirstLetterToAppearTwice.java && java FirstLetterToAppearTwice
 */
import java.util.HashSet;
import java.util.Set;

public class FirstLetterToAppearTwice {

    // ========== HASHSET OF SEEN CHARACTERS ==========
    private static char repeatedCharacter(String s) {
        Set<Character> seen = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (seen.contains(c)) {
                return c;
            }
            seen.add(c);
        }

        // Unreachable per the problem's guarantee that a repeated
        // letter always exists, but Java requires every path to return.
        return ' ';
    }

    public static void main(String[] args) {
        String s1 = "abccbaacz";
        System.out.println("s1 = \"" + s1 + "\"");
        System.out.println("repeatedCharacter(s1) = '" + repeatedCharacter(s1) + "'");

        String s2 = "abcdd";
        System.out.println("s2 = \"" + s2 + "\"");
        System.out.println("repeatedCharacter(s2) = '" + repeatedCharacter(s2) + "'");
    }
}

