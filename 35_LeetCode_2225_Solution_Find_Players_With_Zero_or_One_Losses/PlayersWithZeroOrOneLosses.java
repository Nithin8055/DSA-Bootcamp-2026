import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 2225 - Find Players With Zero or One Losses
 *
 * Concept: Count losses per player in a HashMap (winners get 0 losses recorded,
 * losers get +1). Then collect players with 0 losses and with exactly 1 loss,
 * and sort each list in increasing order.
 *
 * Complexity: Time O(n log n) (n = unique players, sorting dominates),
 *             Space O(n) for the map.
 *
 * Run:
 *   javac PlayersWithZeroOrOneLosses.java
 *   java PlayersWithZeroOrOneLosses
 */
public class PlayersWithZeroOrOneLosses {

    public static List<List<Integer>> findWinners(int[][] matches) {
        Map<Integer, Integer> losses = new HashMap<>();
        for (int[] match : matches) {
            int winner = match[0];
            int loser = match[1];
            losses.put(winner, losses.getOrDefault(winner, 0));
            losses.put(loser, losses.getOrDefault(loser, 0) + 1);
        }

        List<Integer> zeroLoss = new ArrayList<>();
        List<Integer> oneLoss = new ArrayList<>();
        for (int player : losses.keySet()) {
            int count = losses.get(player);
            if (count == 0) {
                zeroLoss.add(player);
            } else if (count == 1) {
                oneLoss.add(player);
            }
        }
        Collections.sort(zeroLoss);
        Collections.sort(oneLoss);

        List<List<Integer>> answer = new ArrayList<>();
        answer.add(zeroLoss);
        answer.add(oneLoss);
        return answer;
    }

    public static void main(String[] args) {
        int[][] m1 = {{1, 3}, {2, 3}, {3, 6}, {5, 6}, {5, 7}, {4, 5}, {4, 8}, {4, 9}, {10, 4}, {10, 9}};
        System.out.println(findWinners(m1)); // [[1, 2, 10], [4, 5, 7, 8]]

        int[][] m2 = {{2, 3}, {1, 3}, {5, 4}, {6, 4}};
        System.out.println(findWinners(m2)); // [[1, 2, 5, 6], []]
    }
}

