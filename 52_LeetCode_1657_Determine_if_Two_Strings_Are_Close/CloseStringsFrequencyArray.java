import java.util.Arrays;

/**
 * LeetCode 1657 - Determine if Two Strings Are Close (Frequency Array Approach)
 *
 * Concept: Two strings are "close" if and only if:
 *  1. They use exactly the same set of characters.
 *  2. The multiset of character frequencies matches between the two
 *     strings (regardless of which letter holds which frequency).
 *
 * The allowed "swap" operation only justifies why character order never
 * matters; the allowed "transform" operation is why frequencies can be
 * freely reassigned between existing letters, so only the sorted frequency
 * values (not which letter has them) need to match.
 *
 * Complexity: Time O(n), Space O(1) (fixed arrays of size 26).
 *
 * Run:
 *   javac CloseStringsFrequencyArray.java
 *   java CloseStringsFrequencyArray
 */
public class CloseStringsFrequencyArray {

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
        System.out.println(closeStrings("abc", "bca"));       // true
        System.out.println(closeStrings("a", "aa"));          // false
        System.out.println(closeStrings("cabbba", "abbccc")); // true
        System.out.println(closeStrings("aabbb", "aaccc"));   // false
    }
}

