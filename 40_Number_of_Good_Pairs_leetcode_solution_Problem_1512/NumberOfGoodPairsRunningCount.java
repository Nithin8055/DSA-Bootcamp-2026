/**
 * LeetCode 1512 - Number of Good Pairs (Running Count, One-Pass Approach)
 *
 * Concept: Scan nums once. Keep count[num] = how many times num has been
 * seen so far. For the current element num, every previously seen equal
 * value forms exactly one new good pair with it, so add count[num] to the
 * result BEFORE incrementing count[num].
 *
 * Complexity: Time O(n) (single pass), Space O(k) where k is the value
 * range (here 101).
 *
 * Run:
 *   javac NumberOfGoodPairsRunningCount.java
 *   java NumberOfGoodPairsRunningCount
 */
public class NumberOfGoodPairsRunningCount {

    public static int numIdenticalPairs(int[] nums) {
        int[] count = new int[101]; // nums[i] <= 100
        int res = 0;
        for (int num : nums) {
            res += count[num]; // pairs formed with earlier equal values
            count[num]++;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(numIdenticalPairs(new int[]{1, 2, 3, 1, 1, 3})); // 4
        System.out.println(numIdenticalPairs(new int[]{1, 1, 1, 1}));       // 6
        System.out.println(numIdenticalPairs(new int[]{1, 2, 3}));          // 0
    }
}

