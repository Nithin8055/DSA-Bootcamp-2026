import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 290 - Word Pattern (Single HashMap Approach)
 *
 * Concept: Map each character of the pattern to the word of s at the same
 * index (same idea as LeetCode 205 - Isomorphic Strings, but the value is a
 * String instead of a char).
 *  - If the pattern character is already mapped, its stored value must equal
 *    the current word (compared with .equals, since words are Strings).
 *  - If it is new, the word must not already be a mapped value
 *    (containsValue), otherwise two characters would share one word.
 *
 * Complexity: Time O(P + S), Space O(S) (map holds up to the words in s).
 *
 * Run:
 *   javac WordPatternHashMap.java
 *   java WordPatternHashMap
 */
public class WordPatternHashMap {

    public static boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> map = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = words[i];

            if (map.containsKey(c)) {
                if (!map.get(c).equals(word)) {
                    return false;
                }
            } else {
                if (map.containsValue(word)) {
                    return false;
                }
                map.put(c, word);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(wordPattern("abba", "dog cat cat dog"));  // true
        System.out.println(wordPattern("abba", "dog cat cat fish")); // false
        System.out.println(wordPattern("aaaa", "dog cat cat dog"));  // false
        System.out.println(wordPattern("abba", "dog dog dog dog")); // false
    }
}

