import java.util.Stack;
/**
 * LeetCode 946 - Validate Stack Sequences
 * Combined demo: runs all three approaches on every test case.
 *
 * Approaches:
 *   1. Simulate with a Stack        - Time O(n), Space O(n)
 *   2. Array + pointer as stack     - Time O(n), Space O(n)
 *   3. Reuse pushed as the stack    - Time O(n), Space O(1)
 *
 * Run:
 *   javac ValidateStackSequences.java
 *   java ValidateStackSequences
 */
public class ValidateStackSequences {
    public static boolean withStack(int[] pushed, int[] popped) {
        Stack<Integer> stack = new Stack<>();
        int j = 0;
        for (int i = 0; i < pushed.length; i++) {
            stack.push(pushed[i]);
            while (!stack.isEmpty() && stack.peek() == popped[j]) {
                stack.pop();
                j++;
            }
        }
        return stack.isEmpty();
    }
    public static boolean withArray(int[] pushed, int[] popped) {
        int[] stack = new int[pushed.length];
        int k = -1;
        int j = 0;
        for (int i = 0; i < pushed.length; i++) {
            stack[++k] = pushed[i];
            while (k >= 0 && stack[k] == popped[j]) {
                k--;
                j++;
            }
        }
        return k == -1;
    }
    public static boolean inPlace(int[] pushed, int[] popped) {
        int k = -1;
        int j = 0;
        for (int i = 0; i < pushed.length; i++) {
            pushed[++k] = pushed[i];
            while (k >= 0 && pushed[k] == popped[j]) {
                k--;
                j++;
            }
        }
        return k == -1;
    }
    public static void main(String[] args) {
        int[][] pushedCases = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1}, {1, 2, 3}, {2, 1, 0}};
        int[][] poppedCases = {{4, 5, 3, 2, 1}, {4, 3, 5, 1, 2}, {1}, {3, 1, 2}, {1, 2, 0}};
        for (int c = 0; c < pushedCases.length; c++) {
            boolean a = withStack(pushedCases[c].clone(), poppedCases[c]);
            boolean b = withArray(pushedCases[c].clone(), poppedCases[c]);
            boolean d = inPlace(pushedCases[c].clone(), poppedCases[c]);
            System.out.println(java.util.Arrays.toString(pushedCases[c]) + " / "
                    + java.util.Arrays.toString(poppedCases[c]) + " -> " + a
                    + " (approaches agree: " + (a == b && b == d) + ")");
        }
        // Expected output:
        // [1, 2, 3, 4, 5] / [4, 5, 3, 2, 1] -> true (approaches agree: true)
        // [1, 2, 3, 4, 5] / [4, 3, 5, 1, 2] -> false (approaches agree: true)
        // [1] / [1] -> true (approaches agree: true)
        // [1, 2, 3] / [3, 1, 2] -> false (approaches agree: true)
        // [2, 1, 0] / [1, 2, 0] -> true (approaches agree: true)
    }
}