/**
 * LeetCode 771: Jewels and Stones.
 *
 * You are given a string jewels representing the types of stones that are
 * jewels, and a string stones representing the stones you have. Each
 * character in stones is a type of stone you have. Return how many of the
 * stones you have are also jewels. Letters are case sensitive, so "a" is
 * considered a different type of stone from "A".
 *
 * Example:
 *   jewels = "aA", stones = "aAAbbbb" -> 3  (a, A, A are jewels)
 *   jewels = "z",  stones = "ZZ"      -> 0  (case sensitive: 'Z' != 'z')
 *
 * Approach - HashSet of jewel types:
 *   1) Put every character of jewels into a Set<Character>.
 *   2) Walk through stones; whenever the current stone is in the set,
 *      increment the answer.
 *   A set gives O(1) average lookup, so each stone is checked in constant
 *   time instead of rescanning the whole jewels string.
 *
 * BEST/AVERAGE/WORST CASE: O(n + m) time, where n = jewels.length() and
 * m = stones.length(). O(1) space - jewels holds distinct letters from an
 * alphabet of at most 52 (26 lowercase + 26 uppercase), so the set is
 * bounded by a constant.
 *
 * Run: javac JewelsAndStones.java && java JewelsAndStones
 */
import java.util.HashSet;
import java.util.Set;

public class JewelsAndStones {

    // ========== HASHSET OF JEWEL TYPES ==========
    private static int numJewelsInStones(String jewels, String stones) {
        Set<Character> jewelSet = new HashSet<>();
        for (int i = 0; i < jewels.length(); i++) {
            jewelSet.add(jewels.charAt(i));
        }

        int result = 0;
        for (int i = 0; i < stones.length(); i++) {
            if (jewelSet.contains(stones.charAt(i))) {
                result++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String jewels1 = "aA", stones1 = "aAAbbbb";
        System.out.println("jewels1 = \"" + jewels1 + "\", stones1 = \"" + stones1 + "\"");
        System.out.println("numJewelsInStones(jewels1, stones1) = " + numJewelsInStones(jewels1, stones1));

        String jewels2 = "z", stones2 = "ZZ";
        System.out.println("jewels2 = \"" + jewels2 + "\", stones2 = \"" + stones2 + "\"");
        System.out.println("numJewelsInStones(jewels2, stones2) = " + numJewelsInStones(jewels2, stones2));
    }
}

