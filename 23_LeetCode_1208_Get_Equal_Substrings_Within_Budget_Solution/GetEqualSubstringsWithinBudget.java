/**
 * LeetCode 1208: Get Equal Substrings Within Budget.
 *
 * You are given two strings s and t of the same length and an integer
 * maxCost. You want to change s to t. Changing the i-th character of s
 * to i-th character of t costs |s[i] - t[i]| (the absolute difference
 * between their ASCII values).
 *
 * Return the maximum length of a substring of s that can be changed to
 * the corresponding substring of t with a cost less than or equal to
 * maxCost. If there is no substring from s that can be changed to its
 * corresponding substring from t, return 0.
 *
 * Example:
 *   s = "abcd", t = "bcdf", maxCost = 3 -> 3  ("abc" -> "bcd" costs 1+1+1=3)
 *   s = "abcd", t = "cdef", maxCost = 3 -> 1  (every single char costs 2,
 *                                              any 2+ chars costs >= 4 > 3)
 *   s = "abcd", t = "acde", maxCost = 0 -> 1  (only s[0]=t[0]='a' is free;
 *                                              everything else costs > 0)
 *
 * Approach - variable-size sliding window (grow then shrink):
 *   Keep a running cost "window" for the current substring s[left..right].
 *   Expand the window one character at a time by moving "right" forward
 *   and adding |s[right] - t[right]| to "window". If the window's cost
 *   ever exceeds maxCost, shrink from the left - removing the cost
 *   contributed by s[left]/t[left] and advancing left - until the window
 *   is affordable again (window <= maxCost). After every step, record the
 *   window's length (right - left + 1) if it's the best seen so far.
 *
 *   Because costs are non-negative (an absolute difference can never be
 *   negative), removing a character from the window can only ever
 *   decrease (or keep equal) the running cost, never increase it - this
 *   monotonic property is exactly what makes "shrink while too
 *   expensive" correct and guarantees the window never needs to be
 *   rebuilt from scratch.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - left and right each traverse the
 * string at most once in total (amortized), never O(n^2) despite the
 * nested while loop. O(1) space - only a handful of int variables are
 * used; no extra arrays are ever allocated.
 *
 * Run: javac GetEqualSubstringsWithinBudget.java && java GetEqualSubstringsWithinBudget
 */
public class GetEqualSubstringsWithinBudget {

    // ========== VARIABLE-SIZE SLIDING WINDOW ==========
    private static int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int window = 0;
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            window += Math.abs(s.charAt(right) - t.charAt(right));

            // Shrink from the left while the window costs too much.
            while (window > maxCost) {
                window -= Math.abs(s.charAt(left) - t.charAt(left));
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String s1 = "abcd", t1 = "bcdf";
        int maxCost1 = 3;
        System.out.println("s1 = \"" + s1 + "\", t1 = \"" + t1 + "\", maxCost1 = " + maxCost1);
        System.out.println("equalSubstring(s1, t1, maxCost1) = " + equalSubstring(s1, t1, maxCost1));

        String s2 = "abcd", t2 = "cdef";
        int maxCost2 = 3;
        System.out.println("s2 = \"" + s2 + "\", t2 = \"" + t2 + "\", maxCost2 = " + maxCost2);
        System.out.println("equalSubstring(s2, t2, maxCost2) = " + equalSubstring(s2, t2, maxCost2));

        String s3 = "abcd", t3 = "acde";
        int maxCost3 = 0;
        System.out.println("s3 = \"" + s3 + "\", t3 = \"" + t3 + "\", maxCost3 = " + maxCost3);
        System.out.println("equalSubstring(s3, t3, maxCost3) = " + equalSubstring(s3, t3, maxCost3));
    }
}

