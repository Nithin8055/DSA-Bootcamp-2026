/**
 * LeetCode 1047 - Remove All Adjacent Duplicates In String
 * Approach 1: StringBuilder used as a stack.
 *
 * Concept:
 *   Removed characters follow LIFO order (the most recently added one is
 *   removed first). A StringBuilder acts as the stack: its last character is
 *   the "top". If the top equals the current character, pop it (deleteCharAt);
 *   otherwise push (append). No extra conversion is needed at the end.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac StringBuilderStack.java
 *   java StringBuilderStack
 */
public class StringBuilderStack {

    public static String removeDuplicates(String s) {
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

