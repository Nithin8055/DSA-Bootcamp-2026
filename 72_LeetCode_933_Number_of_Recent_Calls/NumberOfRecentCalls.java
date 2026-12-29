/**
 * LeetCode 933 - Number of Recent Calls
 * Combined demo running both approaches side by side.
 *
 * Concept:
 *   Count the requests whose time lies in [t - 3000, t]. Requests arrive with
 *   strictly increasing times, so this is a sliding window that only moves
 *   forward; the oldest request leaves first (a queue).
 *
 * Complexity: List version Time O(1) amortized, Space O(n);
 *             Queue version Time O(1) amortized, Space O(1).
 *
 * Run:
 *   javac NumberOfRecentCalls.java
 *   java NumberOfRecentCalls
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class NumberOfRecentCalls {

    /** Approach 1: ArrayList + start index. */
    static class ListRecentCounter {
        private final List<Integer> times = new ArrayList<>();
        private int start = 0;

        public int ping(int t) {
            times.add(t);
            while (times.get(start) < t - 3000) {
                start++;
            }
            int end = times.size() - 1;
            return end - start + 1;
        }
    }

    /** Approach 2: Queue as the window. */
    static class QueueRecentCounter {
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
        ListRecentCounter listCounter = new ListRecentCounter();
        QueueRecentCounter queueCounter = new QueueRecentCounter();
        for (int t : pings) {
            int first = listCounter.ping(t);
            int second = queueCounter.ping(t);
            System.out.println("ping(" + t + ") = " + first
                    + (first == second ? "" : "  (MISMATCH: " + second + ")"));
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

