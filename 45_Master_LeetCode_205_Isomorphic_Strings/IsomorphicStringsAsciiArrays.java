import java.util.Arrays;

/**
 * LeetCode 205 - Isomorphic Strings (Two ASCII Arrays Approach)
 *
 * Concept: Characters come from a bounded set (256 ASCII codes), so two
 * int arrays replace the map: sToT[a] = t-character mapped from a, and
 * tToS[b] = s-character mapped to b. Both start at -1 (unmapped). If neither
 * side is mapped, record both directions; otherwise both stored values must
 * agree with the current pair.
 *
 * Complexity: Time O(n), Space O(1) (two fixed arrays of 256).
 *
 * Run:
 *   javac IsomorphicStringsAsciiArrays.java
 *   java IsomorphicStringsAsciiArrays
 */
public class IsomorphicStringsAsciiArrays {

    public static boolean isIsomorphic(String s, String t) {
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
        System.out.println(isIsomorphic("egg", "add"));     // true
        System.out.println(isIsomorphic("foo", "bar"));     // false
        System.out.println(isIsomorphic("paper", "title")); // true
        System.out.println(isIsomorphic("ab", "aa"));       // false
        System.out.println(isIsomorphic("abc", "abd"));     // true
    }
}

