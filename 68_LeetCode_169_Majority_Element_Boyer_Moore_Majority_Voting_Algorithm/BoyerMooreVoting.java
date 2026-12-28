/**
 * LeetCode 169 - Majority Element
 * Approach 3: Boyer-Moore Majority Voting Algorithm.
 *
 * Concept:
 *   Keep one candidate and a vote count. A value equal to the candidate adds a
 *   vote, a different value removes one. When the count hits zero, the next
 *   value becomes the new candidate. The majority element has more occurrences
 *   than all other values combined, so its votes can never be fully cancelled
 *   and it is the candidate left at the end.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac BoyerMooreVoting.java
 *   java BoyerMooreVoting
 */
public class BoyerMooreVoting {

    public static int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;

        for (int value : nums) {
            if (count == 0) {
                candidate = value; // previous candidate was fully cancelled out
            }
            if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        int[][] tests = {
                {3, 2, 3},
                {2, 2, 1, 1, 1, 2, 2},
                {1},
                {6, 5, 5},
                {10, 9, 9, 9, 10},
                {1, 2, 3, 3, 3}
        };
        for (int[] nums : tests) {
            System.out.println(majorityElement(nums));
        }
        // Expected output:
        // 3
        // 2
        // 1
        // 5
        // 9
        // 3
    }
}

