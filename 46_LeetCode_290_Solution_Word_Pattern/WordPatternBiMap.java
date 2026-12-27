import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 290 - Word Pattern (Two HashMaps, Bidirectional Approach)
 *
 * Concept: Instead of relying on map.containsValue() (which scans values),
 * keep two maps - one per direction:
 *   charToWord: pattern character -> word
 *   wordToChar: word -> pattern character
 * If neither side has been mapped yet, record both directions. Otherwise,
 * both existing entries must agree with the current (character, word) pair.
 *
 * Complexity: Time O(P + S), Space O(S).
 *
 * Run:
 *   javac WordPatternBiMap.java
 *   java WordPatternBiMap
 */
public class WordPatternBiMap {

    public static boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, String> charToWord = new HashMap<>();
        Map<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String word = words[i];

            if (!charToWord.containsKey(c) && !wordToChar.containsKey(word)) {
                charToWord.put(c, word);
                wordToChar.put(word, c);
            } else if (!word.equals(charToWord.get(c)) || c != wordToChar.getOrDefault(word, '\0')) {
                return false;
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

