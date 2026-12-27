import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 205 - Isomorphic Strings
 *
 * Two strings are isomorphic if the characters of s can be replaced to get t,
 * using a consistent one-to-one mapping (order preserved).
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashMap + containsValue
 *  2. Two ASCII arrays (size 256) tracking s->t and t->s
 *
 * Complexity: Time O(n), Space O(1) (bounded character set) for both.
 *
 * Run:
 *   javac IsomorphicStrings.java
 *   java IsomorphicStrings
 */
public class IsomorphicStrings {

    public static boolean isIsomorphicHashMap(String s, String t) {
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

    public static boolean isIsomorphicArrays(String s, String t) {
        int[] sToT = new int[256];
        int[] tToS = new int[256];
        Arrays.fill(sToT, -1);
        Arrays.fill(tToS, -1);
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (sToT[a] == -1 && tToS[b] == -1) {
                sToT[a] = b;
                tToS[b] = a;
            } else if (sToT[a] != b || tToS[b] != a) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[][] tests = {
                {"egg", "add"},
                {"foo", "bar"},
                {"paper", "title"},
                {"ab", "aa"},
                {"abc", "abd"}
        };
        for (String[] test : tests) {
            boolean viaMap = isIsomorphicHashMap(test[0], test[1]);
            boolean viaArrays = isIsomorphicArrays(test[0], test[1]);
            assert viaMap == viaArrays : "Mismatch between approaches!";
            System.out.println(viaMap);
        }
    }
}

