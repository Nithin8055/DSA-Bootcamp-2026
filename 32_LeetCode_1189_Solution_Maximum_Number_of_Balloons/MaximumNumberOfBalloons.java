/**
 * LeetCode 1189: Maximum Number of Balloons.
 *
 * Given a string text, you want to use the characters of text to form as
 * many instances of the word "balloon" as possible. You can use each
 * character in text at most once. Return the maximum number of instances
 * that can be formed.
 *
 * Example:
 *   text = "nlaebolko"        -> 1
 *   text = "loonbalxballpoon" -> 2
 *   text = "leetcode"         -> 0
 *
 * Approach - count the needed letters, then take the bottleneck:
 *   1) Count only the letters of "balloon" (b, a, l, o, n) in a
 *      Map<Character, Integer>; every other character is ignored.
 *   2) The word "balloon" needs b x1, a x1, n x1, l x2, o x2.
 *      - Letters needed once: b, a, n -> use their counts directly.
 *      - Letters needed twice: l, o -> each balloon consumes two, so
 *        they allow count / 2 balloons (integer division).
 *   3) The answer is limited by the scarcest ingredient:
 *        min(b, a, n, l / 2, o / 2)
 *      (like having many sockets but only one washing machine - the
 *      smallest resource decides the result).
 *   A missing letter must count as 0, so use getOrDefault(c, 0).
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, where n = text.length() - a single
 * pass to count. O(1) space - the map holds at most 5 entries.
 *
 * Run: javac MaximumNumberOfBalloons.java && java MaximumNumberOfBalloons
 */
import java.util.HashMap;
import java.util.Map;

public class MaximumNumberOfBalloons {

    // ========== COUNT LETTERS, THEN TAKE THE BOTTLENECK ==========
    private static int maxNumberOfBalloons(String text) {
        Map<Character, Integer> count = new HashMap<>();

        for (char c : text.toCharArray()) {
            if (c == 'b' || c == 'a' || c == 'l' || c == 'o' || c == 'n') {
                count.put(c, count.getOrDefault(c, 0) + 1);
            }
        }

        int singles = Math.min(
                count.getOrDefault('b', 0),
                Math.min(count.getOrDefault('a', 0), count.getOrDefault('n', 0)));

        int doubles = Math.min(
                count.getOrDefault('l', 0) / 2,
                count.getOrDefault('o', 0) / 2);

        return Math.min(singles, doubles);
    }

    public static void main(String[] args) {
        String text1 = "nlaebolko";
        System.out.println("text1 = \"" + text1 + "\"");
        System.out.println("maxNumberOfBalloons(text1) = " + maxNumberOfBalloons(text1));

        String text2 = "loonbalxballpoon";
        System.out.println("text2 = \"" + text2 + "\"");
        System.out.println("maxNumberOfBalloons(text2) = " + maxNumberOfBalloons(text2));

        String text3 = "leetcode";
        System.out.println("text3 = \"" + text3 + "\"");
        System.out.println("maxNumberOfBalloons(text3) = " + maxNumberOfBalloons(text3));
    }
}

