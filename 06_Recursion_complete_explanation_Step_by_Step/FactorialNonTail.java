/**
 * Factorial using non-tail recursion.
 *
 * Non-tail recursion: after the recursive call returns, there is still
 * work to do (the multiplication by n), so each call must wait on the
 * stack for the deeper call to finish.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(n) space (call stack depth)
 *
 * Run: javac FactorialNonTail.java && java FactorialNonTail
 */
public class FactorialNonTail {

    // ========== FACTORIAL (NON-TAIL) ==========
    public static int factorialNonTail(int n) {
        // Base case: stop the recursion
        if (n == 1) {
            return 1;
        }
        // Recursive case: n multiplied by the factorial of a smaller number
        return n * factorialNonTail(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("factorialNonTail(5) = " + factorialNonTail(5));
    }
}
