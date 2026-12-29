/**
 * LeetCode 1544 - Make The String Great
 * Approach 1: StringBuilder as a stack + ASCII difference of 32.
 *
 * Concept:
 *   Two letters are the same letter in different cases exactly when their
 *   ASCII codes differ by 32 ('a' = 97, 'A' = 65). Scan the string; if the top
 *   of the stack (last character of the builder) forms such a pair with the
 *   current character, pop it, otherwise push the current character.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac AsciiDifferenceStack.java
 *   java AsciiDifferenceStack
 */
public class AsciiDifferenceStack {

    public static String makeGood(String s) {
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

