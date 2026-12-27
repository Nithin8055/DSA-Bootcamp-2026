import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 20 - Valid Parentheses
 *
 * Given a string containing just '(', ')', '{', '}', '[' and ']', determine
 * if the input string is valid: brackets must close in the correct order
 * and every closing bracket must match the most recent unclosed opener of
 * the same type.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac ValidParentheses.java
 *   java ValidParentheses
 */
public class ValidParentheses {

    public static boolean isValid(String s) {
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');

        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (pairs.containsValue(c)) {
                // c is an opening bracket
                stack.push(c);
            } else {
                // c is a closing bracket
                if (stack.isEmpty() || stack.pop() != pairs.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] tests = {"()", "()[]{}", "(]", "([)]", "{[]}"};
        for (String test : tests) {
            System.out.println(isValid(test));
        }
    }
}

