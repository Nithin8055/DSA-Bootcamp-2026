import java.util.Stack;

/**
 * LeetCode 155 - Min Stack
 * Approach 1: two stacks; the min stack gets one entry for EVERY push.
 *
 * Idea: minStack.peek() is always the minimum of everything currently in the
 * main stack. Push the smaller of (value, current minimum); pop both stacks
 * together.
 *
 * Complexity: every operation O(1); Space O(n)
 *
 * Run:
 *   javac MinStackEveryPush.java
 *   java MinStackEveryPush
 */
public class MinStackEveryPush {

    private final Stack<Integer> stack = new Stack<>();
    private final Stack<Integer> minStack = new Stack<>();

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val < minStack.peek()) {
            minStack.push(val);
        } else {
            minStack.push(minStack.peek()); // repeat the current minimum
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }

    public static void main(String[] args) {
        MinStackEveryPush s = new MinStackEveryPush();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("top = " + s.top());
        System.out.println("getMin = " + s.getMin());

        s = new MinStackEveryPush();
        s.push(1);
        s.push(-1);
        s.push(-1);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());

        s = new MinStackEveryPush();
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

