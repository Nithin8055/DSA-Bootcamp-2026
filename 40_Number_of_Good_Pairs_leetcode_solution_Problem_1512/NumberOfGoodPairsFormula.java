/**
 * LeetCode 1512 - Number of Good Pairs (Combinatorics Formula Approach)
 *
 * Concept: Build a frequency array count[value] = how many times value
 * appears in nums. For every distinct value with frequency c, the number
 * of good pairs it contributes is C(c, 2) = c * (c - 1) / 2. Sum this over
 * all values.
 *
 * Complexity: Time O(n) to build the frequency array + O(k) to scan it
 * (k = value range, here 101), Space O(k).
 *
 * Run:
 *   javac NumberOfGoodPairsFormula.java
 *   java NumberOfGoodPairsFormula
 */
public class NumberOfGoodPairsFormula {

    public static int numIdenticalPairs(int[] nums) {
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

    public static void main(String[] args) {
        System.out.println(numIdenticalPairs(new int[]{1, 2, 3, 1, 1, 3})); // 4
        System.out.println(numIdenticalPairs(new int[]{1, 1, 1, 1}));       // 6
        System.out.println(numIdenticalPairs(new int[]{1, 2, 3}));          // 0
    }
}

