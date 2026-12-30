import java.util.Stack;

/**
 * LeetCode 2434 - Using a Robot to Print the Lexicographically Smallest String
 * Approach 1: Greedy stack + minimum-suffix array.
 *
 * Concept:
 *   The robot's string t behaves like a stack. Scan s from left to right and
 *   push every character onto the stack. After pushing s[i], keep popping the
 *   top of the stack onto the paper while the top is <= the smallest character
 *   in the remaining part s[i+1..]. If a strictly smaller character is still
 *   to come, the top must wait, because writing it now would make the paper
 *   larger than necessary.
 *   minSuffix[i] stores the smallest character in s[i..n-1] (computed from
 *   the back). minSuffix[n] is a sentinel larger than 'z' meaning "nothing
 *   left", so everything gets popped at the end.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac MinSuffixStack.java
 *   java MinSuffixStack
 */
public class MinSuffixStack {

    public static String robotWithString(String s) {
        int n = s.length();

        // minSuffix[i] = smallest character in s[i..n-1]; sentinel at index n
        char[] minSuffix = new char[n + 1];
        minSuffix[n] = (char) ('z' + 1);
        for (int i = n - 1; i >= 0; i--) {
            minSuffix[i] = (char) Math.min(s.charAt(i), minSuffix[i + 1]);
        }

        Stack<Character> t = new Stack<>();
        StringBuilder paper = new StringBuilder();

        for (int i = 0; i < n; i++) {
            t.push(s.charAt(i));
            while (!t.isEmpty() && t.peek() <= minSuffix[i + 1]) {
                paper.append(t.pop());
            }
        }
        return paper.toString();
    }

    public static void main(String[] args) {
        String[] inputs = {"zza", "bac", "bdda", "baca", "a", "cba", "abc"};
        for (String input : inputs) {
            System.out.println("\"" + input + "\" -> \"" + robotWithString(input) + "\"");
        }
        // Expected output:
        // "zza" -> "azz"
        // "bac" -> "abc"
        // "bdda" -> "addb"
        // "baca" -> "aacb"
        // "a" -> "a"
        // "cba" -> "abc"
        // "abc" -> "abc"
    }
}


