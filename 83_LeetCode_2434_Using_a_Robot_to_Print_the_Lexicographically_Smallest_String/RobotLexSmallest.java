import java.util.Stack;

/**
 * LeetCode 2434 - Using a Robot to Print the Lexicographically Smallest String
 * Combined demo: runs both approaches on every test case and checks that they
 * agree.
 *
 * Approaches:
 *   1. Greedy stack + minimum-suffix array     - Time O(n), Space O(n)
 *   2. Greedy stack + remaining-letter counts  - Time O(n), Space O(n)
 *
 * Run:
 *   javac RobotLexSmallest.java
 *   java RobotLexSmallest
 */
public class RobotLexSmallest {

    public static String minSuffixStack(String s) {
        int n = s.length();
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

    public static String frequencyCountStack(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        Stack<Character> t = new Stack<>();
        StringBuilder paper = new StringBuilder();
        int smallest = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            count[c - 'a']--;
            t.push(c);

            while (smallest < 26 && count[smallest] == 0) {
                smallest++;
            }
            while (!t.isEmpty() && (smallest == 26 || t.peek() - 'a' <= smallest)) {
                paper.append(t.pop());
            }
        }
        return paper.toString();
    }

    public static void main(String[] args) {
        String[] inputs = {"zza", "bac", "bdda", "baca", "a", "cba", "abc"};
        for (String input : inputs) {
            String first = minSuffixStack(input);
            String second = frequencyCountStack(input);
            System.out.println("\"" + input + "\" -> \"" + first + "\" (approaches agree: "
                    + first.equals(second) + ")");
        }
        // Expected output:
        // "zza" -> "azz" (approaches agree: true)
        // "bac" -> "abc" (approaches agree: true)
        // "bdda" -> "addb" (approaches agree: true)
        // "baca" -> "aacb" (approaches agree: true)
        // "a" -> "a" (approaches agree: true)
        // "cba" -> "abc" (approaches agree: true)
        // "abc" -> "abc" (approaches agree: true)
    }
}

