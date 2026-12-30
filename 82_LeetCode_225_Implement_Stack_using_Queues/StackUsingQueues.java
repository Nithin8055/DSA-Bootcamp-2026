import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 225 - Implement Stack using Queues
 * Combined demo: runs both designs through the same operations and checks
 * that they agree.
 *
 * Approaches:
 *   1. Two queues (push reorders)   - push O(n), others O(1)
 *   2. One queue (rotate on push)   - push O(n), others O(1)
 *
 * Run:
 *   javac StackUsingQueues.java
 *   java StackUsingQueues
 */
public class StackUsingQueues {

    interface MyStack {
        void push(int x);
        int pop();
        int top();
        boolean empty();
    }

    static class TwoQueueStack implements MyStack {
        private final Queue<Integer> q1 = new LinkedList<>();
        private final Queue<Integer> q2 = new LinkedList<>();

        public void push(int x) {
            while (!q2.isEmpty()) {
                q1.add(q2.poll());
            }
            q2.add(x);
            while (!q1.isEmpty()) {
                q2.add(q1.poll());
            }
        }

        public int pop() {
            return q2.poll();
        }

        public int top() {
            return q2.peek();
        }

        public boolean empty() {
            return q2.isEmpty();
        }
    }

    static class OneQueueStack implements MyStack {
        private final Queue<Integer> queue = new LinkedList<>();

        public void push(int x) {
            int size = queue.size();
            queue.add(x);
            while (size > 0) {
                queue.add(queue.poll());
                size--;
            }
        }

        public int pop() {
            return queue.poll();
        }

        public int top() {
            return queue.peek();
        }

        public boolean empty() {
            return queue.isEmpty();
        }
    }

    static String scenarioOne(MyStack s) {
        List<String> out = new ArrayList<>();
        s.push(1);               out.add("null");
        s.push(2);               out.add("null");
        out.add(String.valueOf(s.top()));
        out.add(String.valueOf(s.pop()));
        out.add(String.valueOf(s.empty()));
        return out.toString();
    }

    static String scenarioTwo(MyStack s) {
        List<String> out = new ArrayList<>();
        s.push(1);               out.add("null");
        s.push(2);               out.add("null");
        s.push(3);               out.add("null");
        out.add(String.valueOf(s.pop()));
        s.push(4);               out.add("null");
        out.add(String.valueOf(s.top()));
        out.add(String.valueOf(s.pop()));
        out.add(String.valueOf(s.pop()));
        out.add(String.valueOf(s.top()));
        out.add(String.valueOf(s.pop()));
        out.add(String.valueOf(s.empty()));
        return out.toString();
    }

    public static void main(String[] args) {
        String a1 = scenarioOne(new TwoQueueStack());
        String b1 = scenarioOne(new OneQueueStack());
        System.out.println("Scenario 1: " + b1 + " (approaches agree: " + a1.equals(b1) + ")");

        String a2 = scenarioTwo(new TwoQueueStack());
        String b2 = scenarioTwo(new OneQueueStack());
        System.out.println("Scenario 2: " + b2 + " (approaches agree: " + a2.equals(b2) + ")");
        // Expected output:
        // Scenario 1: [null, null, 2, 2, false] (approaches agree: true)
        // Scenario 2: [null, null, null, 3, null, 4, 4, 2, 1, 1, true] (approaches agree: true)
    }
}

