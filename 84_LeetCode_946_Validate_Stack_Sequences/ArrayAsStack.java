/**
 * LeetCode 946 - Validate Stack Sequences
 * Approach 2: an int array plus a pointer k replaces the Stack object.
 *
 * Idea: push = stack[++k] = value, pop = k--. The sequences are valid
 * exactly when k returns to -1 (empty).
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac ArrayAsStack.java
 *   java ArrayAsStack
 */
public class ArrayAsStack {

    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        int[] stack = new int[pushed.length];
        int k = -1; // index of the top; -1 means empty
        int j = 0;
        for (int i = 0; i < pushed.length; i++) {
            stack[++k] = pushed[i];                 // push
            while (k >= 0 && stack[k] == popped[j]) {
                k--;                                // pop
                j++;
            }
        }
        return k == -1;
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

