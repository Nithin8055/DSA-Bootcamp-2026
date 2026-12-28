/**
 * LeetCode 844 - Backspace String Compare
 * Approach 2: Two pointers from the end with skip counters (follow-up solution).
 *
 * Concept:
 *   Walking backwards, a '#' tells us how many characters to its left are
 *   erased. Keep a skip counter per string: '#' increments it, and every
 *   character met while the counter is positive is skipped (counter - 1).
 *   When both pointers rest on "real" characters, compare them.
 *   If one string is exhausted while the other still has a real character,
 *   the strings differ.
 *
 * Complexity: Time O(n + m), Space O(1)
 *
 * Run:
 *   javac TwoPointersFromEnd.java
 *   java TwoPointersFromEnd
 */
public class TwoPointersFromEnd {

    public static boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        int skipS = 0;
        int skipT = 0;

        while (i >= 0 || j >= 0) {
            // Move i to the next real character of s
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    skipS++;
                    i--;
                } else if (skipS > 0) {
                    skipS--;
                    i--;
                } else {
                    break;
                }
            }

            // Move j to the next real character of t
            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    skipT++;
                    j--;
                } else if (skipT > 0) {
                    skipT--;
                    j--;
                } else {
                    break;
                }
            }

            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) {
                    return false;
                }
            } else if (i >= 0 || j >= 0) {
                return false; // one string still has a real character, the other does not
            }

            i--;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        String[][] cases = {
                {"ab#c", "ad#c"},
                {"ab##", "c#d#"},
                {"a#c", "b"},
                {"a##c", "#a#c"},
                {"xywrrmp", "xywrrmu#p"},
                {"bxj##tw", "bxo#j##tw"},
                {"abc", "ab"},
                {"", "a#"}
        };
        for (String[] c : cases) {
            System.out.println(backspaceCompare(c[0], c[1]));
        }
        // Expected output:
        // true
        // true
        // false
        // true
        // true
        // true
        // false
        // true
    }
}

