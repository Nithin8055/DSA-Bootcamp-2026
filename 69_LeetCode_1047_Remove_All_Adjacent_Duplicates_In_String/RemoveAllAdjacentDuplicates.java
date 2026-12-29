/**
 * LeetCode 1047 - Remove All Adjacent Duplicates In String
 * Combined demo running both stack approaches on every test case.
 *
 * Concept:
 *   The most recently kept character is the first one to be removed (LIFO),
 *   so a stack simulates the repeated removal in a single pass.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac RemoveAllAdjacentDuplicates.java
 *   java RemoveAllAdjacentDuplicates
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class RemoveAllAdjacentDuplicates {

    /** Approach 1: StringBuilder as a stack. */
    public static String withStringBuilder(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int top = stack.length() - 1;
            if (top >= 0 && stack.charAt(top) == current) {
                stack.deleteCharAt(top);
            } else {
                stack.append(current);
            }
        }
        return stack.toString();
    }

    /** Approach 2: explicit Deque used as a stack. */
    public static String withCharacterStack(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (!stack.isEmpty() && stack.peek() == current) {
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

    public static void main(String[] args) {
        String[] cases = {"abbaca", "azxxzy", "abccba", "a", "aaa", "aaaa", ""};
        for (String s : cases) {
            String first = withStringBuilder(s);
            String second = withCharacterStack(s);
            System.out.println("\"" + s + "\" -> \"" + first + "\""
                    + (first.equals(second) ? "" : "  (MISMATCH: \"" + second + "\")"));
        }
        // Expected output:
        // "abbaca" -> "ca"
        // "azxxzy" -> "ay"
        // "abccba" -> ""
        // "a" -> "a"
        // "aaa" -> "a"
        // "aaaa" -> ""
        // "" -> ""
    }
}

