import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * LeetCode 232 - Implement Queue using Stacks
 * Approach 2: Lazy transfer, amortized O(1) for every operation.
 *
 * Concept:
 *   push always goes onto stack1 (the input stack). stack2 (the output stack)
 *   serves pop/peek. Only when stack2 is empty are all elements moved from
 *   stack1 to stack2, which reverses their order so the oldest is on top.
 *   Each element is moved at most once, so a sequence of m operations costs
 *   O(m) in total.
 *
 * Complexity: push O(1), pop amortized O(1), peek amortized O(1),
 *             empty O(1); Space O(n)
 *
 * Run:
 *   javac AmortizedQueue.java
 *   java AmortizedQueue
 */
public class AmortizedQueue {

    /** Queue built on two stacks; every operation is amortized O(1). */
    static class MyQueue {
        private final Stack<Integer> stack1 = new Stack<>(); // input stack
        private final Stack<Integer> stack2 = new Stack<>(); // output stack

        public void push(int x) {
            stack1.push(x);
        }

        public int pop() {
            peek(); // makes sure stack2 holds the front element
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
        System.out.println("Scenario 1: " + scenarioOne(new MyQueue()));
        System.out.println("Scenario 2: " + scenarioTwo(new MyQueue()));
        // Expected output:
        // Scenario 1: [null, null, 1, 1, false]
        // Scenario 2: [null, null, null, 1, null, 2, 3, 4, 4, true]
    }
}

