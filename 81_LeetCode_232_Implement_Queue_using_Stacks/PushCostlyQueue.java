import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * LeetCode 232 - Implement Queue using Stacks
 * Approach 1: Make push expensive, keep stack2 always in queue order.
 *
 * Concept:
 *   stack2 always has the oldest element on top, so pop/peek/empty only touch
 *   stack2. To push x: move everything from stack2 to stack1 (this reverses
 *   it), push x onto the now empty stack2, then move everything back. The new
 *   element ends up at the bottom, the oldest on top.
 *
 * Complexity: push O(n), pop O(1), peek O(1), empty O(1); Space O(n)
 *
 * Run:
 *   javac PushCostlyQueue.java
 *   java PushCostlyQueue
 */
public class PushCostlyQueue {

    /** Queue built on two stacks; push is O(n), pop/peek/empty are O(1). */
    static class MyQueue {
        private final Stack<Integer> stack1 = new Stack<>(); // helper
        private final Stack<Integer> stack2 = new Stack<>(); // front of the queue on top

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
        System.out.println("Scenario 1: " + scenarioOne(new MyQueue()));
        System.out.println("Scenario 2: " + scenarioTwo(new MyQueue()));
        // Expected output:
        // Scenario 1: [null, null, 1, 1, false]
        // Scenario 2: [null, null, null, 1, null, 2, 3, 4, 4, true]
    }
}

