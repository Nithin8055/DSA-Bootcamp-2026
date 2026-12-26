/**
 * LeetCode 2260: Minimum Consecutive Cards to Pick Up.
 *
 * You are given an integer array cards, where cards[i] represents the
 * value of the i-th card. A pair of cards are matching if the cards have
 * the same value. Return the minimum number of consecutive cards you
 * have to pick up to have a pair of matching cards among the picked
 * cards. If it is impossible to have matching cards, return -1.
 *
 * Example:
 *   cards = [3,4,2,3,4,7] -> 4   (picking up cards[0..3] = [3,4,2,3]
 *                                 gives a matching pair of 3s)
 *   cards = [1,0,5,3]     -> -1  (no two cards share the same value)
 *
 * Approach - HashMap of "last seen index" per value:
 *   Walk through cards left to right, keeping a Map<Integer, Integer>
 *   that records the most recent index at which each value was seen.
 *   For the card at index i with value v:
 *     - If v was already seen before (at some earlier index j stored in
 *       the map), then cards[j..i] is a consecutive run that contains a
 *       matching pair (the two copies of v at its ends). Its length is
 *       i - j + 1 - a candidate for the minimum answer.
 *     - Whether or not v was seen before, update the map so that v now
 *       maps to the CURRENT index i - this keeps the map always holding
 *       each value's MOST RECENT occurrence, which guarantees that any
 *       future match found for v produces the shortest possible
 *       consecutive run (the closest previous occurrence, not an older,
 *       farther one).
 *
 *   Track the minimum length seen across every match found this way; if
 *   no match is ever found, return -1.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, where n = cards.length - every
 * index is visited once, and each HashMap get/put is O(1) on average.
 * O(min(n, V)) space, where V is the number of distinct card values -
 * the map holds at most one entry per distinct value encountered so far
 * (never more than n entries total).
 *
 * Run: javac MinimumConsecutiveCardsToPickUp.java && java MinimumConsecutiveCardsToPickUp
 */
import java.util.HashMap;
import java.util.Map;

public class MinimumConsecutiveCardsToPickUp {

    // ========== HASHMAP OF "LAST SEEN INDEX" PER VALUE ==========
    private static int minimumCardPickup(int[] cards) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < cards.length; i++) {
            int value = cards[i];

            if (lastSeen.containsKey(value)) {
                int j = lastSeen.get(value);
                minLen = Math.min(minLen, i - j + 1);
            }

            // Always refresh to the MOST RECENT index for this value.
            lastSeen.put(value, i);
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }

    public static void main(String[] args) {
        int[] cards1 = {3, 4, 2, 3, 4, 7};
        System.out.println("cards1 = " + java.util.Arrays.toString(cards1));
        System.out.println("minimumCardPickup(cards1) = " + minimumCardPickup(cards1));

        int[] cards2 = {1, 0, 5, 3};
        System.out.println("cards2 = " + java.util.Arrays.toString(cards2));
        System.out.println("minimumCardPickup(cards2) = " + minimumCardPickup(cards2));
    }
}

