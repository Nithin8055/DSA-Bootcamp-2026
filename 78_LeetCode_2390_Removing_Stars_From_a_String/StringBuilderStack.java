/**
 * LeetCode 2390 - Removing Stars From a String
 * Approach 1: StringBuilder used as a stack.
 *
 * Concept:
 *   A star removes the closest non-star character on its left (plus itself).
 *   Because future stars are unknown, scan left to right and treat the
 *   StringBuilder like a stack: append every normal character, and on a star
 *   delete the last character (deleteCharAt(length - 1)).
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac StringBuilderStack.java
 *   java StringBuilderStack
 */
public class StringBuilderStack {

    public static String removeStars(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '*') {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }

    public static void main(String[] args) {
        String[] inputs = {"leet**cod*e", "erase*****", "abc", "a*b*c*", "ab**c"};
        for (String input : inputs) {
            System.out.println("\"" + input + "\" -> \"" + removeStars(input) + "\"");
        }
        // Expected output:
        // "leet**cod*e" -> "lecoe"
        // "erase*****" -> ""
        // "abc" -> "abc"
        // "a*b*c*" -> ""
        // "ab**c" -> "c"
    }
}

