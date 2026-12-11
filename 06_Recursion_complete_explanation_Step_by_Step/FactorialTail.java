/**
 * Factorial using tail recursion with an accumulator.
 *
 * Tail recursion: the recursive call is the very last action, so nothing
 * remains to do after it returns. The running product is carried down
 * through the "answer" parameter (the accumulator) instead of being
 * computed on the way back up.
 *
 * Note: Java does not guarantee tail call optimization, so this still
 * uses one stack frame per call.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(n) space (call stack depth)
 *
 * Run: javac FactorialTail.java && java FactorialTail
 */
public class FactorialTail {

    // ========== FACTORIAL (TAIL, WITH ACCUMULATOR) ==========
    public static int factorialTail(int n) {
        return helper(n, 1);
    }

    private static int helper(int n, int answer) {
        // Base case: the accumulator already holds the final answer
        if (n == 1) {
            return answer;
        }
        // Recursive case: multiply before the call, nothing left to do after
        return helper(n - 1, answer * n);
    }

    public static void main(String[] args) {
        System.out.println("factorialTail(5) = " + factorialTail(5));
    }
}
