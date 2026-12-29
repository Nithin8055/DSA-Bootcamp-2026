/**
 * LeetCode 933 - Number of Recent Calls
 * Approach 2: Queue (FIFO) as the sliding window.
 *
 * Concept:
 *   The request that leaves the window is always the oldest one, which is
 *   First In First Out. Add t at the tail; while the head is older than
 *   t - 3000, poll it. The queue size is the answer, so no index counters
 *   are needed and old requests are freed.
 *
 * Complexity: Time O(1) amortized per ping, Space O(1) because the queue never
 *             holds more than 3001 times (a constant).
 *
 * Run:
 *   javac QueueSlidingWindow.java
 *   java QueueSlidingWindow
 */
import java.util.LinkedList;
import java.util.Queue;

public class QueueSlidingWindow {

    static class RecentCounter {
        private final Queue<Integer> window = new LinkedList<>();

        public int ping(int t) {
            window.add(t);
            while (!window.isEmpty() && window.peek() < t - 3000) {
                window.poll();
            }
            return window.size();
        }
    }

    private static void run(int[] pings) {
        RecentCounter counter = new RecentCounter();
        for (int t : pings) {
            System.out.println("ping(" + t + ") = " + counter.ping(t));
        }
    }

    public static void main(String[] args) {
        run(new int[]{1, 100, 3001, 3002});
        System.out.println("--");
        run(new int[]{10, 3010, 3011});
        // Expected output:
        // ping(1) = 1
        // ping(100) = 2
        // ping(3001) = 3
        // ping(3002) = 3
        // --
        // ping(10) = 1
        // ping(3010) = 2
        // ping(3011) = 2
    }
}

