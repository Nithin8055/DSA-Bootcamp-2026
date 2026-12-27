import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 205 - Isomorphic Strings (HashMap Approach)
 *
 * Concept: Map each character of s to the character of t at the same index.
 *  - If the s-character is already mapped, its stored value must equal the
 *    current t-character.
 *  - If it is new, the t-character must not already be a mapped value
 *    (containsValue), otherwise two characters would share one target.
 *
 * Complexity: Time O(n), Space O(1) (map holds at most 256 characters).
 *
 * Run:
 *   javac IsomorphicStringsHashMap.java
 *   java IsomorphicStringsHashMap
 */
public class IsomorphicStringsHashMap {

    public static boolean isIsomorphic(String s, String t) {
        Map<Character, Character> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (map.containsKey(a)) {
                if (map.get(a) != b) {
                    return false;
                }
            } else {
                if (map.containsValue(b)) {
                    return false;
                }
                map.put(a, b);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isIsomorphic("egg", "add"));     // true
        System.out.println(isIsomorphic("foo", "bar"));     // false
        System.out.println(isIsomorphic("paper", "title")); // true
        System.out.println(isIsomorphic("ab", "aa"));       // false
        System.out.println(isIsomorphic("abc", "abd"));     // true
    }
}

