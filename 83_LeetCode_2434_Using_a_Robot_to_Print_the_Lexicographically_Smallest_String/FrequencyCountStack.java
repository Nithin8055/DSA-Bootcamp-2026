import java.util.Stack;

/**
 * LeetCode 2434 - Using a Robot to Print the Lexicographically Smallest String
 * Approach 2 (bonus): Greedy stack + frequency count of the remaining characters.
 *
 * Concept:
 *   Same greedy rule as the minimum-suffix version, but the "smallest
 *   character still to come" is found from a count[26] array instead of a
 *   precomputed suffix array. Every time a character is read it is removed
 *   from the counts of the remaining part, then pushed. The smallest
 *   remaining letter only moves forward, so a single pointer suffices.
 *
 * Complexity: Time O(n), Space O(n) for the stack (the count array is O(1))
 *
 * Run:
 *   javac FrequencyCountStack.java
 *   java FrequencyCountStack
 */
public class FrequencyCountStack {

    public static String robotWithString(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        Stack<Character> t = new Stack<>();
        StringBuilder paper = new StringBuilder();
        int smallest = 0; // index of the smallest letter that still has count > 0

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            count[c - 'a']--;   // c is no longer part of the remaining text
            t.push(c);

            while (smallest < 26 && count[smallest] == 0) {
                smallest++;
            }
            // smallest == 26 means nothing remains, so everything can be popped
            while (!t.isEmpty() && (smallest == 26 || t.peek() - 'a' <= smallest)) {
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

