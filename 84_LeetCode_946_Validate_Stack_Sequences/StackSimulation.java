import java.util.Stack;

/**
 * LeetCode 946 - Validate Stack Sequences
 * Approach 1: simulate the operations with a real Stack.
 *
 * Idea: walk through pushed; after every push, pop while the top of the
 * stack equals the next expected value in popped. The sequences are valid
 * exactly when the stack ends up empty.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac StackSimulation.java
 *   java StackSimulation
 */
public class StackSimulation {

    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> stack = new Stack<>();
        int j = 0; // next value expected in popped
        for (int i = 0; i < pushed.length; i++) {
            stack.push(pushed[i]);
            while (!stack.isEmpty() && stack.peek() == popped[j]) {
                stack.pop();
                j++;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(validateStackSequences(new int[]{1, 2, 3, 4, 5}, new int[]{4, 5, 3, 2, 1}));
        System.out.println(validateStackSequences(new int[]{1, 2, 3, 4, 5}, new int[]{4, 3, 5, 1, 2}));
        System.out.println(validateStackSequences(new int[]{1}, new int[]{1}));
        System.out.println(validateStackSequences(new int[]{1, 2, 3}, new int[]{3, 1, 2}));
        System.out.println(validateStackSequences(new int[]{2, 1, 0}, new int[]{1, 2, 0}));
        // Expected output:
        // true
        // false
        // true
        // false
        // true
    }
}

