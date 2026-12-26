/**
 * LeetCode 1456: Maximum Number of Vowels in a Substring of Given Length.
 *
 * Given a string s and an integer k, return the maximum number of vowel
 * letters ('a', 'e', 'i', 'o', 'u') in any substring of s with length k.
 *
 * Example:
 *   s = "abciiidef", k = 3 -> 3   (the substring "iii" has 3 vowels)
 *   s = "aeiou",     k = 2 -> 2   (every length-2 substring has 2 vowels)
 *   s = "leetcode",  k = 3 -> 2   (the substring "lee" has 2 vowels)
 *   s = "rhythms",   k = 4 -> 0   (no vowels at all in this word)
 *   s = "tryhard",   k = 4 -> 1   (every length-4 window has at most 1 vowel)
 *
 * Approach - fixed-size sliding window:
 *   Build the very first window s[0..k-1] by counting how many of its
 *   characters are vowels - call this running count "window". Track the
 *   best count seen so far in "result", seeded with the first window's
 *   count (NOT 0 - otherwise a string with zero vowels anywhere would
 *   incorrectly look like the loop below never ran).
 *
 *   Then slide the window one character at a time from left = 0 while
 *   right runs from k to s.length() - 1:
 *     - The character leaving the window is at index left (the OLD
 *       left edge). If it was a vowel, subtract 1 from "window".
 *     - The character entering the window is at index right (the NEW
 *       right edge). If it is a vowel, add 1 to "window".
 *     - Update result = max(result, window).
 *     - Advance left and right together (right advances via the for-loop
 *       update, left is incremented manually in the loop body).
 *
 *   Each character is only ever added once (when it enters the window)
 *   and removed once (when it leaves the window), so the whole string is
 *   scanned in a single O(n) pass - no nested loops, no rebuilding of
 *   substrings.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, where n = s.length() - the initial
 * window costs O(k) and the slide costs O(n - k), for a combined O(n).
 * O(1) space - only a handful of int variables are used; no extra
 * arrays or substrings are ever allocated.
 *
 * Run: javac MaximumVowelsInSubstring.java && java MaximumVowelsInSubstring
 */
public class MaximumVowelsInSubstring {

    // ========== FIXED-SIZE SLIDING WINDOW ==========
    private static int maxVowels(String s, int k) {
        int window = 0;

        // Build the first window: s[0..k-1].
        for (int right = 0; right < k; right++) {
            window += isVowel(s.charAt(right));
        }

        int result = window;

        // Slide the window across the rest of the string.
        int left = 0;
        for (int right = k; right < s.length(); right++) {
            // The character leaving the window (old left edge).
            window -= isVowel(s.charAt(left));
            // The character entering the window (new right edge).
            window += isVowel(s.charAt(right));

            result = Math.max(result, window);
            left++;
        }

        return result;
    }

    // Returns 1 if c is a vowel ('a', 'e', 'i', 'o', 'u'), else 0.
    // Returning an int (instead of a boolean) lets the caller add/subtract
    // the result directly without a separate if-condition.
    private static int isVowel(char c) {
        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') ? 1 : 0;
    }

    public static void main(String[] args) {
        String s1 = "abciiidef";
        int k1 = 3;
        System.out.println("s1 = \"" + s1 + "\", k1 = " + k1);
        System.out.println("maxVowels(s1, k1) = " + maxVowels(s1, k1));

        String s2 = "aeiou";
        int k2 = 2;
        System.out.println("s2 = \"" + s2 + "\", k2 = " + k2);
        System.out.println("maxVowels(s2, k2) = " + maxVowels(s2, k2));

        String s3 = "leetcode";
        int k3 = 3;
        System.out.println("s3 = \"" + s3 + "\", k3 = " + k3);
        System.out.println("maxVowels(s3, k3) = " + maxVowels(s3, k3));

        String s4 = "rhythms";
        int k4 = 4;
        System.out.println("s4 = \"" + s4 + "\", k4 = " + k4);
        System.out.println("maxVowels(s4, k4) = " + maxVowels(s4, k4));

        String s5 = "tryhard";
        int k5 = 4;
        System.out.println("s5 = \"" + s5 + "\", k5 = " + k5);
        System.out.println("maxVowels(s5, k5) = " + maxVowels(s5, k5));
    }
}

