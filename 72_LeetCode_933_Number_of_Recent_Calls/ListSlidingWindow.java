/**
 * LeetCode 933 - Number of Recent Calls
 * Approach 1: ArrayList + sliding window (start index).
 *
 * Concept:
 *   Store every request time in a list. The window of "recent" requests is
 *   the part of the list with times in [t - 3000, t]. A start index i moves
 *   forward while list[i] < t - 3000. The window size is (last index - i + 1).
 *   Times are strictly increasing, so the start index never moves backwards.
 *
 * Complexity: Time O(1) amortized per ping (at most 3000 times are counted),
 *             Space O(n) because the list keeps all old requests.
 *
 * Run:
 *   javac ListSlidingWindow.java
 *   java ListSlidingWindow
 */
import java.util.ArrayList;
import java.util.List;

public class ListSlidingWindow {

    static class RecentCounter {
        private final List<Integer> times = new ArrayList<>();
        private int start = 0; // first index still inside the window

        public int ping(int t) {
            times.add(t);
            while (times.get(start) < t - 3000) {
                start++;
            }
            int end = times.size() - 1;
            return end - start + 1;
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

