/**
 * LeetCode 844 - Backspace String Compare (Combined Demo)
 *
 * '#' means a backspace key press. Two strings are equal if the text they
 * produce is equal. Both approaches are run on the same test cases:
 *   1. Stack                              - Time O(n + m), Space O(n + m)
 *   2. Two pointers from the end          - Time O(n + m), Space O(1)
 *
 * Run:
 *   javac BackspaceStringCompare.java
 *   java BackspaceStringCompare
 */
import java.util.Stack;

public class BackspaceStringCompare {

    // ========== APPROACH 1: STACK ==========
    public static boolean usingStack(String s, String t) {
        return build(s).equals(build(t));
    }

    private static Stack<Character> build(String text) {
        Stack<Character> stack = new Stack<>();
        for (char ch : text.toCharArray()) {
            if (ch == '#') {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(ch);
            }
        }
        return stack;
    }

    // ========== APPROACH 2: TWO POINTERS FROM THE END ==========
    public static boolean usingTwoPointers(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        int skipS = 0;
        int skipT = 0;

        while (i >= 0 || j >= 0) {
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
                return false;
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
            boolean first = usingStack(c[0], c[1]);
            boolean second = usingTwoPointers(c[0], c[1]);
            System.out.println(first);
            if (first != second) {
                System.out.println("MISMATCH: " + second);
            }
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

