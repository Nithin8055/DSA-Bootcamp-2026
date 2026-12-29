/**
 * LeetCode 1047 - Remove All Adjacent Duplicates In String
 * Approach 2: Explicit Stack of characters (ArrayDeque).
 *
 * Concept:
 *   Same LIFO idea as the StringBuilder version, but with a real stack. The
 *   stack must be drained at the end to build the result string, which costs
 *   an extra pass and a temporary StringBuilder.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac CharacterStack.java
 *   java CharacterStack
 */
import java.util.ArrayDeque;
import java.util.Deque;

public class CharacterStack {

    public static String removeDuplicates(String s) {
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
        // Iterating from the bottom of the stack gives the original order.
        java.util.Iterator<Character> it = stack.descendingIterator();
        while (it.hasNext()) {
            result.append(it.next());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] cases = {"abbaca", "azxxzy", "abccba", "a", "aaa", "aaaa", ""};
        for (String s : cases) {
            System.out.println("\"" + s + "\" -> \"" + removeDuplicates(s) + "\"");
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

