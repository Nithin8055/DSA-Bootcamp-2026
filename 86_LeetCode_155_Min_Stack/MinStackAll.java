import java.util.Stack;

/**
 * LeetCode 155 - Min Stack
 * Combined demo: runs all three designs through the same operations and
 * prints the results side by side.
 *
 * Approaches:
 *   1. Min stack with an entry for every push   - O(1) per op, Space O(n)
 *   2. Min stack with only new minimums (<=)    - O(1) per op, Space O(n)
 *   3. Min stack with (value, count) entries    - O(1) per op, Space O(n)
 *
 * Run:
 *   javac MinStackAll.java
 *   java MinStackAll
 */
public class MinStackAll {

    /** Common interface so one test routine can drive every design. */
    interface MinStack {
        void push(int val);
        void pop();
        int top();
        int getMin();
    }

    static class EveryPush implements MinStack {
        private final Stack<Integer> stack = new Stack<>();
        private final Stack<Integer> minStack = new Stack<>();

        public void push(int val) {
            stack.push(val);
            minStack.push(minStack.isEmpty() || val < minStack.peek() ? val : minStack.peek());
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
    }

    static class Compact implements MinStack {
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
    }

    static class WithCounts implements MinStack {
        private final Stack<Integer> stack = new Stack<>();
        private final Stack<int[]> minStack = new Stack<>();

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
    }

    /** Runs the three scenarios and returns the results as one line. */
    static String runScenarios(MinStack factory[]) {
        StringBuilder out = new StringBuilder();

        MinStack s = factory[0];
        s.push(-2);
        s.push(0);
        s.push(-3);
        out.append(s.getMin()).append(' ');
        s.pop();
        out.append(s.top()).append(' ');
        out.append(s.getMin()).append(" | ");

        s = factory[1];
        s.push(1);
        s.push(-1);
        s.push(-1);
        out.append(s.getMin()).append(' ');
        s.pop();
        out.append(s.getMin()).append(' ');
        s.pop();
        out.append(s.getMin()).append(" | ");

        s = factory[2];
        s.push(5);
        s.push(6);
        s.push(7);
        out.append(s.getMin()).append(' ');
        s.push(3);
        out.append(s.getMin()).append(' ');
        s.pop();
        out.append(s.getMin());
        return out.toString();
    }

    public static void main(String[] args) {
        String first = runScenarios(new MinStack[]{new EveryPush(), new EveryPush(), new EveryPush()});
        String second = runScenarios(new MinStack[]{new Compact(), new Compact(), new Compact()});
        String third = runScenarios(new MinStack[]{new WithCounts(), new WithCounts(), new WithCounts()});

        System.out.println("Every push  : " + first);
        System.out.println("Compact     : " + second);
        System.out.println("With counts : " + third);
        System.out.println("All agree   : " + (first.equals(second) && second.equals(third)));
        // Expected output:
        // Every push  : -3 0 -2 | -1 -1 1 | 5 3 5
        // Compact     : -3 0 -2 | -1 -1 1 | 5 3 5
        // With counts : -3 0 -2 | -1 -1 1 | 5 3 5
        // All agree   : true
    }
}

