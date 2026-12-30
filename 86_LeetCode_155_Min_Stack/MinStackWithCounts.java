import java.util.Stack;

/**
 * LeetCode 155 - Min Stack
 * Approach 3: two stacks; the min stack stores each minimum once together
 * with a count of how many copies are currently in the main stack.
 *
 * Idea: entries are int[]{value, count}. A new smaller value is pushed with
 * count 1, an equal value increments the count of the top entry. On pop, if
 * the popped value equals the minimum, decrement the count and remove the
 * entry when it reaches 0.
 *
 * Complexity: every operation O(1); Space O(n) worst case
 *
 * Run:
 *   javac MinStackWithCounts.java
 *   java MinStackWithCounts
 */
public class MinStackWithCounts {

    private final Stack<Integer> stack = new Stack<>();
    private final Stack<int[]> minStack = new Stack<>(); // {value, count}

    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val < minStack.peek()[0]) {
            minStack.push(new int[]{val, 1});
        } else if (val == minStack.peek()[0]) {
            minStack.peek()[1]++;
        }
    }

    public void pop() {
        int removed = stack.pop();
        if (removed == minStack.peek()[0]) {
            minStack.peek()[1]--;
            if (minStack.peek()[1] == 0) {
                minStack.pop();
            }
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek()[0];
    }

    public static void main(String[] args) {
        MinStackWithCounts s = new MinStackWithCounts();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("top = " + s.top());
        System.out.println("getMin = " + s.getMin());

        s = new MinStackWithCounts();
        s.push(1);
        s.push(-1);
        s.push(-1);
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());
        s.pop();
        System.out.println("getMin = " + s.getMin());

        s = new MinStackWithCounts();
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

