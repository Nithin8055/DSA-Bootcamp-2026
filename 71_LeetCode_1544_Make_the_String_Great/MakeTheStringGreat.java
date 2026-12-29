/**
 * LeetCode 1544 - Make The String Great
 * Combined demo running both approaches on every test case.
 *
 * Concept:
 *   Adjacent pairs of the same letter in different cases cancel out, and a
 *   removal can create a new pair, so the most recently kept character is
 *   compared first (LIFO) - a stack.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac MakeTheStringGreat.java
 *   java MakeTheStringGreat
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class MakeTheStringGreat {

    /** Approach 1: StringBuilder stack + ASCII difference of 32. */
    public static String withAsciiDifference(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (stack.length() > 0
                    && Math.abs(stack.charAt(stack.length() - 1) - current) == 32) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(current);
            }
        }
        return stack.toString();
    }

    /** Approach 2: Deque stack + Character.toLowerCase comparison. */
    public static String withCaseInsensitiveStack(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (!stack.isEmpty() && isBadPair(stack.peek(), current)) {
                stack.pop();
            } else {
                stack.push(current);
            }
        }
        StringBuilder result = new StringBuilder();
        Iterator<Character> it = stack.descendingIterator();
        while (it.hasNext()) {
            result.append(it.next());
        }
        return result.toString();
    }

    private static boolean isBadPair(char a, char b) {
        return a != b && Character.toLowerCase(a) == Character.toLowerCase(b);
    }

    public static void main(String[] args) {
        String[] cases = {"leEeetcode", "abBAcC", "s", "aA", "Aa", "abAB", "cCbBaA", ""};
        for (String s : cases) {
            String first = withAsciiDifference(s);
            String second = withCaseInsensitiveStack(s);
            System.out.println("\"" + s + "\" -> \"" + first + "\""
                    + (first.equals(second) ? "" : "  (MISMATCH: \"" + second + "\")"));
        }
        // Expected output:
        // "leEeetcode" -> "leetcode"
        // "abBAcC" -> ""
        // "s" -> "s"
        // "aA" -> ""
        // "Aa" -> ""
        // "abAB" -> "abAB"
        // "cCbBaA" -> ""
        // "" -> ""
    }
}

