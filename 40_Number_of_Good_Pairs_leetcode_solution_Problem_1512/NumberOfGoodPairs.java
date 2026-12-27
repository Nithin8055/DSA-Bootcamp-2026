/**
 * LeetCode 1512 - Number of Good Pairs
 *
 * A pair (i, j) is "good" if nums[i] == nums[j] and i < j.
 * Return the total number of good pairs.
 *
 * This file contains both approaches discussed in the guide:
 *  1. Combinatorics formula: count the frequency of each value, then add
 *     C(c, 2) = c * (c - 1) / 2 for every frequency c.
 *  2. Running count: scan nums once, adding count[num] (how many equal
 *     values were already seen) to the result before incrementing it.
 *
 * Complexity: Time O(n), Space O(k) where k is the value range (<= 100).
 *
 * Run:
 *   javac NumberOfGoodPairs.java
 *   java NumberOfGoodPairs
 */
public class NumberOfGoodPairs {

    public static int numIdenticalPairsFormula(int[] nums) {
        int[] count = new int[101]; // nums[i] <= 100
        for (int num : nums) {
            count[num]++;
        }
        int res = 0;
        for (int c : count) {
            res += c * (c - 1) / 2;
        }
        return res;
    }

    public static int numIdenticalPairsRunningCount(int[] nums) {
        int[] count = new int[101]; // nums[i] <= 100
        int res = 0;
        for (int num : nums) {
            res += count[num]; // pairs with every equal value already seen
            count[num]++;
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] tests = {
                {1, 2, 3, 1, 1, 3},
                {1, 1, 1, 1},
                {1, 2, 3}
        };
        for (int[] nums : tests) {
            int formula = numIdenticalPairsFormula(nums);
            int running = numIdenticalPairsRunningCount(nums);
            assert formula == running : "Mismatch between approaches!";
            System.out.println(formula);
        }
    }
}

