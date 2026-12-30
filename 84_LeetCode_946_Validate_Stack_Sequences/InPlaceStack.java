/**
 * LeetCode 946 - Validate Stack Sequences
 * Approach 3: reuse the pushed array itself as the stack (modifies pushed).
 *
 * Idea: the stack top index k never exceeds the read index i, so writing
 * pushed[++k] = pushed[i] never overwrites a value that is still unread.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac InPlaceStack.java
 *   java InPlaceStack
 */
public class InPlaceStack {

    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        int k = -1;
        int j = 0;
        for (int i = 0; i < pushed.length; i++) {
            pushed[++k] = pushed[i];                // k <= i, so unread values are safe
            while (k >= 0 && pushed[k] == popped[j]) {
                k--;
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

