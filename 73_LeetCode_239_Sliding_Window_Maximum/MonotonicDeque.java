/**
 * LeetCode 239 - Sliding Window Maximum
 * Approach 2: Monotonic decreasing deque of indices.
 *
 * Concept:
 *   Keep a deque of INDICES whose values are in decreasing order from front
 *   to back, so the front always holds the index of the window maximum.
 *     1. Pop from the back while the back value is smaller than the current
 *        value (it can never be a maximum again).
 *     2. Add the current index at the back.
 *     3. If the front index has left the window (front == i - k), remove it.
 *     4. Once the first window is complete (i >= k - 1), record the front.
 *   Indices (not values) are stored so the expired front can be recognised.
 *
 * Complexity: Time O(n) (each index is added and removed at most once),
 *             Space O(k) for the deque
 *
 * Run:
 *   javac MonotonicDeque.java
 *   java MonotonicDeque
 */
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MonotonicDeque {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        int next = 0; // next free slot in result

        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.addLast(i);

            if (deque.peekFirst() == i - k) {
                deque.pollFirst();
            }

            if (i >= k - 1) {
                result[next++] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] arrays = {
                {4, 3, 2, 0, 5, 9, 1, 2},
                {1, 3, -1, -3, 5, 3, 6, 7},
                {1},
                {9, 11},
                {5, 4, 3, 2, 1},
                {1, 2, 3, 4, 5},
                {-7, -8, 7, 5, 7, 1, 6, 0}
        };
        int[] ks = {3, 3, 1, 2, 3, 3, 4};
        for (int c = 0; c < arrays.length; c++) {
            System.out.println(Arrays.toString(arrays[c]) + ", k=" + ks[c]
                    + " -> " + Arrays.toString(maxSlidingWindow(arrays[c], ks[c])));
        }
        // Expected output:
        // [4, 3, 2, 0, 5, 9, 1, 2], k=3 -> [4, 3, 5, 9, 9, 9]
        // [1, 3, -1, -3, 5, 3, 6, 7], k=3 -> [3, 3, 5, 5, 6, 7]
        // [1], k=1 -> [1]
        // [9, 11], k=2 -> [11]
        // [5, 4, 3, 2, 1], k=3 -> [5, 4, 3]
        // [1, 2, 3, 4, 5], k=3 -> [3, 4, 5]
        // [-7, -8, 7, 5, 7, 1, 6, 0], k=4 -> [7, 7, 7, 7, 7]
    }
}

