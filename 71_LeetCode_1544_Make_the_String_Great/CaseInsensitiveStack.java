/**
 * LeetCode 1544 - Make The String Great
 * Approach 2: Explicit Deque stack + case comparison with the Character API.
 *
 * Concept:
 *   Same LIFO idea, but the "bad pair" test is written without ASCII
 *   arithmetic: the letters are different characters (so the case differs)
 *   yet equal after Character.toLowerCase.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac CaseInsensitiveStack.java
 *   java CaseInsensitiveStack
 */
import java.util.ArrayDeque;
import java.util.Deque;

public class CaseInsensitiveStack {

    private static boolean isBadPair(char a, char b) {
        return a != b && Character.toLowerCase(a) == Character.toLowerCase(b);
    }

    public static String makeGood(String s) {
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
        // Bottom of the stack first gives the original order.
        java.util.Iterator<Character> it = stack.descendingIterator();
        while (it.hasNext()) {
            result.append(it.next());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] cases = {"leEeetcode", "abBAcC", "s", "aA", "Aa", "abAB", "cCbBaA", ""};
        for (String s : cases) {
            System.out.println("\"" + s + "\" -> \"" + makeGood(s) + "\"");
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

