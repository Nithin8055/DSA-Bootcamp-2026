import java.util.Stack;

/**
 * LeetCode 155 - Min Stack
 * Approach 2: two stacks; the min stack only grows when a new minimum
 * (smaller OR EQUAL) arrives.
 *
 * Idea: duplicates of the minimum must be stored too (<=). Otherwise popping
 * one copy would remove the minimum while another copy is still in the stack.
 * On pop, remove from minStack only if the popped value equals its top.
 * Integers are compared with equals(), not ==.
 *
 * Complexity: every operation O(1); Space O(n) worst case, often less
 *
 * Run:
 *   javac MinStackCompact.java
 *   java MinStackCompact
 */
public class MinStackCompact {

    private final Stack<Integer> stack = new Stack<>();
    private final Stack<Integer> minStack = new Stack<>();

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    public void pop() {
        Integer removed = stack.pop();
        if (removed.equals(minStack.peek())) {
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }

    public static void main(String[] args) {
        MinStackCompact s = new MinStackCompact();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("top = " + s.top());
        System.out.println("getMin = " + s.getMin());

        s = new MinStackCompact();
        s.push(1);
        s.push(-1);
        s.push(-1);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());

        s = new MinStackCompact();
        s.push(5);
        s.push(6);
        s.push(7);
        System.out.println("getMin = " + s.getMin());
        s.push(3);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());
        // Expected output:
        // getMin = -3
        // top = 0
        // getMin = -2
        // getMin = -1
        // getMin = -1
        // getMin = 1
        // getMin = 5
        // getMin = 3
        // getMin = 5
    }
}

