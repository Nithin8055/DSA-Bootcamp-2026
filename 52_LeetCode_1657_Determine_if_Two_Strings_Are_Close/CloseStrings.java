import java.util.Arrays;

/**
 * LeetCode 1657 - Determine if Two Strings Are Close
 *
 * Two strings are "close" if they contain the same set of characters and
 * the same multiset of character frequencies (which letter holds which
 * frequency doesn't matter, since the allowed "transform" operation can
 * relabel characters freely).
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac CloseStrings.java
 *   java CloseStrings
 */
public class CloseStrings {

    public static boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for (char c : word1.toCharArray()) {
            freq1[c - 'a']++;
        }
        for (char c : word2.toCharArray()) {
            freq2[c - 'a']++;
        }

        // Both strings must use exactly the same set of characters.
        for (int i = 0; i < 26; i++) {
            if ((freq1[i] > 0) != (freq2[i] > 0)) {
                return false;
            }
        }

        // The multiset of frequencies must match.
        Arrays.sort(freq1);
        Arrays.sort(freq2);
        return Arrays.equals(freq1, freq2);
    }

    public static void main(String[] args) {
        String[] words1 = {"abc", "a", "cabbba", "aabbb"};
        String[] words2 = {"bca", "aa", "abbccc", "aaccc"};

        for (int i = 0; i < words1.length; i++) {
            System.out.println(closeStrings(words1[i], words2[i]));
        }
    }
}

