/**
 * LeetCode 58: Length of Last Word.
 *
 * Given a string s consisting of words and spaces, return the length of
 * the last word in the string. A word is a maximal substring consisting
 * of non-space characters only. The string contains only English letters
 * and spaces, and it contains at least one word.
 *
 * Example:
 *   s = "Hello World" -> 5   ("World")
 *   s = "   fly me   to   the moon  " -> 4   ("moon")
 *   s = "luffy is still joyboy" -> 6   ("joyboy")
 *
 * Approach: scan the string from the END backward.
 *   - Skip (but don't count) any trailing spaces after the string ends.
 *   - Count consecutive non-space characters - that's the last word's
 *     length so far.
 *   - As soon as a space is hit AFTER we've already started counting
 *     (result > 0), the last word is complete - return immediately.
 * This single backward pass avoids needing to find both the start and
 * end of the last word in two separate steps, and naturally handles any
 * amount of trailing whitespace.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time (worst case: the whole string is one
 * word, so the loop scans every character), O(1) extra space
 *
 * Run: javac LengthOfLastWord.java && java LengthOfLastWord
 */
public class LengthOfLastWord {

    private static int lengthOfLastWord(String s) {
        int result = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) != ' ') {
                result++;
            } else if (result > 0) {
                // We've already counted characters of the last word, and
                // now hit the space just before it - the word is done.
                return result;
            }
            // If result is still 0 here, this space is just trailing
            // whitespace after the string's logical end - keep skipping.
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("lengthOfLastWord(\"Hello World\") = " + lengthOfLastWord("Hello World"));
        System.out.println("lengthOfLastWord(\"   fly me   to   the moon  \") = " + lengthOfLastWord("   fly me   to   the moon  "));
        System.out.println("lengthOfLastWord(\"luffy is still joyboy\") = " + lengthOfLastWord("luffy is still joyboy"));
    }
}
