import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 290 - Word Pattern
 *
 * Given a pattern and a string s, find out if s follows the same pattern:
 * there must be a bijection between every letter in pattern and every
 * (space-separated) word in s.
 *
 * This file contains both approaches discussed in the guide:
 *  1. Single HashMap + containsValue (matches the video, mirrors the
 *     Isomorphic Strings HashMap solution)
 *  2. Two HashMaps, one per direction (bonus, avoids value scanning)
 *
 * Complexity: Time O(P + S), Space O(S) for both, where P = pattern length
 * and S = length of string s.
 *
 * Run:
 *   javac WordPattern.java
 *   java WordPattern
 */
public class WordPattern {

    public static boolean wordPatternHashMap(String pattern, String s) {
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

    public static boolean wordPatternBiMap(String pattern, String s) {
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
        String[] patterns = {"abba", "abba", "aaaa", "abba"};
        String[] strings = {
                "dog cat cat dog",
                "dog cat cat fish",
                "dog cat cat dog",
                "dog dog dog dog"
        };

        for (int i = 0; i < patterns.length; i++) {
            boolean viaMap = wordPatternHashMap(patterns[i], strings[i]);
            boolean viaBiMap = wordPatternBiMap(patterns[i], strings[i]);
            assert viaMap == viaBiMap : "Mismatch between approaches!";
            System.out.println(viaMap);
        }
    }
}

