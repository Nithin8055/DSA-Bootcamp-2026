/**
 * LeetCode 844 - Backspace String Compare
 * Approach 1: Stack (simulate the keyboard).
 *
 * Concept:
 *   Push every normal character; on '#', pop if the stack is not empty.
 *   After processing both strings, the two stacks are equal exactly when the
 *   typed results are equal.
 *
 * Complexity: Time O(n + m), Space O(n + m)
 *
 * Run:
 *   javac StackApproach.java
 *   java StackApproach
 */
import java.util.Stack;

public class StackApproach {

    public static boolean backspaceCompare(String s, String t) {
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

