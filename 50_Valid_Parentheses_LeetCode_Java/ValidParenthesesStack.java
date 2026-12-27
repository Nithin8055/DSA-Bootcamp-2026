import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 20 - Valid Parentheses (Stack-Based Approach)
 *
 * Concept: Push every opening bracket onto a stack. On a closing bracket,
 * pop the stack and verify it matches the corresponding opener; if the
 * stack is empty or the popped bracket doesn't match, the string is
 * invalid. At the end, the stack must be empty (no unclosed openers left).
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac ValidParenthesesStack.java
 *   java ValidParenthesesStack
 */
public class ValidParenthesesStack {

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
        System.out.println(isValid("()"));       // true
        System.out.println(isValid("()[]{}"));   // true
        System.out.println(isValid("(]"));       // false
        System.out.println(isValid("([)]"));     // false
        System.out.println(isValid("{[]}"));     // true
    }
}

