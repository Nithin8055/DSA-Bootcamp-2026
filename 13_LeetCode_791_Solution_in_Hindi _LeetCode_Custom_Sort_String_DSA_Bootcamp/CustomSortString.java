import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 791: Custom Sort String.
 *
 * You are given two strings order and s. All the characters of order are
 * unique and were sorted in some custom order previously.
 *
 * Permute the characters of s so that they match the order that order was
 * sorted. More specifically, if a character x occurs before a character y
 * in order, then x should occur before y in the permuted string.
 *
 * Return any permutation of s that satisfies this property. Characters in
 * s that do not appear in order may be placed anywhere in the result,
 * relative to one another.
 *
 * Example:
 *   order = "cba", s = "abcd" -> one valid answer: "cbad" (d can be anywhere)
 *
 * Approach: count the frequency of every character in s with a 26-length
 * array (s is lowercase English letters). Characters that are NOT in order
 * are appended to the result immediately (their relative position among
 * themselves doesn't matter). Then walk through order and, for each
 * character, append it as many times as it occurred in s - this
 * reconstructs the required relative ordering in one pass.
 *
 * A HashSet of order's characters gives an O(1) "is this character
 * constrained by order?" check instead of a slower String.contains(...)
 * scan (O(order.length()) every time).
 *
 * BEST/AVERAGE/WORST CASE: O(n + m) time where n = s.length(),
 * m = order.length(); O(1) extra space (26-length array/set is constant)
 *
 * Run: javac CustomSortString.java && java CustomSortString
 */
public class CustomSortString {

    private static String customSortString(String order, String s) {
        // Step 1: record which characters are constrained by `order`.
        Set<Character> orderSet = new HashSet<Character>();
        for (char c : order.toCharArray()) {
            orderSet.add(c);
        }

        // Step 2: count how many times each letter appears in s, and
        // immediately append the unconstrained letters to the result.
        int[] count = new int[26];
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (orderSet.contains(ch)) {
                count[ch - 'a']++;
            } else {
                sb.append(ch);
            }
        }

        // Step 3: walk through `order`; append each character as many
        // times as it occurred in s, which reproduces the exact relative
        // order required by `order`.
        for (char c : order.toCharArray()) {
            int frequency = count[c - 'a'];
            while (frequency-- > 0) {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("customSortString(\"cba\", \"abcd\") = " + customSortString("cba", "abcd"));
        System.out.println("customSortString(\"cbafg\", \"abcd\") = " + customSortString("cbafg", "abcd"));
        System.out.println("customSortString(\"kqep\", \"pekeq\") = " + customSortString("kqep", "pekeq"));
    }
}
