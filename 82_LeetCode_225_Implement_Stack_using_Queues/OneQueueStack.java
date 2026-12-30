import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 225 - Implement Stack using Queues
 * Approach 2 (follow-up): A single queue, rotate after every push.
 *
 * Concept:
 *   Save size = queue.size() BEFORE adding x. Add x at the back, then take the
 *   first `size` elements from the front and add them to the back again. That
 *   rotates all the old elements behind x, so x is now at the front, which is
 *   where pop/top read from.
 *
 * Complexity: push O(n), pop O(1), top O(1), empty O(1); Space O(n)
 *
 * Run:
 *   javac OneQueueStack.java
 *   java OneQueueStack
 */
public class OneQueueStack {

    /** Stack built on one queue; the front of the queue is the top. */
    static class MyStack {
        private final Queue<Integer> queue = new LinkedList<>();

        public void push(int x) {
            int size = queue.size();   // number of OLD elements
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
        System.out.println("Scenario 1: " + scenarioOne(new MyStack()));
        System.out.println("Scenario 2: " + scenarioTwo(new MyStack()));
        // Expected output:
        // Scenario 1: [null, null, 2, 2, false]
        // Scenario 2: [null, null, null, 3, null, 4, 4, 2, 1, 1, true]
    }
}

