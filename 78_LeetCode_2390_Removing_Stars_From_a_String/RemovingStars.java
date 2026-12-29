/**
 * LeetCode 2390 - Removing Stars From a String
 * Combined demo: runs both approaches on every test case and checks that they
 * agree.
 *
 * Approaches:
 *   1. StringBuilder as a stack         - Time O(n), Space O(n)
 *   2. Char array with a write pointer  - Time O(n), Space O(n), no deletions
 *
 * Run:
 *   javac RemovingStars.java
 *   java RemovingStars
 */
public class RemovingStars {

    public static String stringBuilderStack(String s) {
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

    public static String charArrayPointers(String s) {
        char[] chars = new char[s.length()];
        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            char c = s.charAt(j);
            if (c == '*') {
                i--;
            } else {
                chars[i] = c;
                i++;
            }
        }
        return new String(chars, 0, i);
    }

    public static void main(String[] args) {
        String[] inputs = {"leet**cod*e", "erase*****", "abc", "a*b*c*", "ab**c"};
        for (String input : inputs) {
            String first = stringBuilderStack(input);
            String second = charArrayPointers(input);
            System.out.println("\"" + input + "\" -> \"" + second + "\" (approaches agree: "
                    + first.equals(second) + ")");
        }
        // Expected output:
        // "leet**cod*e" -> "lecoe" (approaches agree: true)
        // "erase*****" -> "" (approaches agree: true)
        // "abc" -> "abc" (approaches agree: true)
        // "a*b*c*" -> "" (approaches agree: true)
        // "ab**c" -> "c" (approaches agree: true)
    }
}

