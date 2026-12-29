/**
 * LeetCode 2390 - Removing Stars From a String
 * Approach 2: Character array with two pointers (no deletions).
 *
 * Concept:
 *   j is the main pointer that scans the input. i is the write pointer: it
 *   marks the next free slot of the kept characters in a char array.
 *     - normal character: chars[i] = c, then i++
 *     - star: i-- (the last kept character is simply "forgotten")
 *   The answer is the first i characters of the array. Nothing is deleted, so
 *   no StringBuilder delete overhead is paid.
 *
 * Complexity: Time O(n), Space O(n) for the char array
 *
 * Run:
 *   javac CharArrayPointers.java
 *   java CharArrayPointers
 */
public class CharArrayPointers {

    public static String removeStars(String s) {
        char[] chars = new char[s.length()];
        int i = 0; // next free slot (write pointer)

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

