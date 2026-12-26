import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 3 - Longest Substring Without Repeating Characters
 *
 * Concept: Sliding window with a map of character -> last seen index.
 * When the current character was seen at an index inside the window
 * (idx >= left), jump `left` to idx + 1. The window length is
 * right - left + 1 after every step.
 *
 * Complexity: Time O(n), Space O(min(n, alphabet size)).
 *
 * Run:
 *   javac LongestSubstringWithoutRepeating.java
 *   java LongestSubstringWithoutRepeating
 */
public class LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        char[] arr = s.toCharArray();
        int result = 0;
        int left = 0;
        for (int right = 0; right < arr.length; right++) {
            Integer idx = lastSeen.get(arr[right]);
            if (idx != null && idx >= left) {
                left = idx + 1; // skip past the earlier duplicate
            }
            lastSeen.put(arr[right], right);
            result = Math.max(result, right - left + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(lengthOfLongestSubstring("abcadabb")); // 4
        System.out.println(lengthOfLongestSubstring("abba"));     // 2
        System.out.println(lengthOfLongestSubstring(""));         // 0
    }
}

