import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 225 - Implement Stack using Queues
 * Approach 1: Two queues, push does the reordering.
 *
 * Concept:
 *   q2 always holds the elements in stack order (the newest element at the
 *   front), so pop/top/empty only touch q2. To push x: move everything from
 *   q2 into the helper q1, put x into the now empty q2, then move everything
 *   back from q1 to q2. The new element ends up in front of the old ones.
 *
 * Complexity: push O(n), pop O(1), top O(1), empty O(1); Space O(n)
 *
 * Run:
 *   javac TwoQueueStack.java
 *   java TwoQueueStack
 */
public class TwoQueueStack {

    /** Stack built on two queues; push is O(n), the rest are O(1). */
    static class MyStack {
        private final Queue<Integer> q1 = new LinkedList<>(); // helper
        private final Queue<Integer> q2 = new LinkedList<>(); // behaves like the stack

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
        System.out.println("Scenario 1: " + scenarioOne(new MyStack()));
        System.out.println("Scenario 2: " + scenarioTwo(new MyStack()));
        // Expected output:
        // Scenario 1: [null, null, 2, 2, false]
        // Scenario 2: [null, null, null, 3, null, 4, 4, 2, 1, 1, true]
    }
}

