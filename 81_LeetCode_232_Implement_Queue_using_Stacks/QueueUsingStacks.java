import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * LeetCode 232 - Implement Queue using Stacks
 * Combined demo: runs both designs through the same operations and checks
 * that they agree.
 *
 * Approaches:
 *   1. Costly push (keep stack2 in queue order) - push O(n), others O(1)
 *   2. Lazy transfer (input/output stacks)      - all operations amortized O(1)
 *
 * Run:
 *   javac QueueUsingStacks.java
 *   java QueueUsingStacks
 */
public class QueueUsingStacks {

    interface MyQueue {
        void push(int x);
        int pop();
        int peek();
        boolean empty();
    }

    static class PushCostlyQueue implements MyQueue {
        private final Stack<Integer> stack1 = new Stack<>();
        private final Stack<Integer> stack2 = new Stack<>();

        public void push(int x) {
            while (!stack2.isEmpty()) {
                stack1.push(stack2.pop());
            }
            stack2.push(x);
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        public int pop() {
            return stack2.pop();
        }

        public int peek() {
            return stack2.peek();
        }

        public boolean empty() {
            return stack2.isEmpty();
        }
    }

    static class AmortizedQueue implements MyQueue {
        private final Stack<Integer> stack1 = new Stack<>();
        private final Stack<Integer> stack2 = new Stack<>();

        public void push(int x) {
            stack1.push(x);
        }

        public int pop() {
            peek();
            return stack2.pop();
        }

        public int peek() {
            if (stack2.isEmpty()) {
                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }
            return stack2.peek();
        }

        public boolean empty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
    }

    static String scenarioOne(MyQueue q) {
        List<String> out = new ArrayList<>();
        q.push(1);               out.add("null");
        q.push(2);               out.add("null");
        out.add(String.valueOf(q.peek()));
        out.add(String.valueOf(q.pop()));
        out.add(String.valueOf(q.empty()));
        return out.toString();
    }

    static String scenarioTwo(MyQueue q) {
        List<String> out = new ArrayList<>();
        q.push(1);               out.add("null");
        q.push(2);               out.add("null");
        q.push(3);               out.add("null");
        out.add(String.valueOf(q.pop()));
        q.push(4);               out.add("null");
        out.add(String.valueOf(q.pop()));
        out.add(String.valueOf(q.pop()));
        out.add(String.valueOf(q.peek()));
        out.add(String.valueOf(q.pop()));
        out.add(String.valueOf(q.empty()));
        return out.toString();
    }

    public static void main(String[] args) {
        String a1 = scenarioOne(new PushCostlyQueue());
        String b1 = scenarioOne(new AmortizedQueue());
        System.out.println("Scenario 1: " + b1 + " (approaches agree: " + a1.equals(b1) + ")");

        String a2 = scenarioTwo(new PushCostlyQueue());
        String b2 = scenarioTwo(new AmortizedQueue());
        System.out.println("Scenario 2: " + b2 + " (approaches agree: " + a2.equals(b2) + ")");
        // Expected output:
        // Scenario 1: [null, null, 1, 1, false] (approaches agree: true)
        // Scenario 2: [null, null, null, 1, null, 2, 3, 4, 4, true] (approaches agree: true)
    }
}

