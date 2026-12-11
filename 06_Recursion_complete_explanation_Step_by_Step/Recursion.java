import java.util.*;

/**
 * Recursion demonstrations: factorial, printing 1..N and N..1,
 * and tail vs non-tail recursion with an accumulator.
 *
 * Run: javac Recursion.java && java Recursion
 */
public class Recursion {

    // ========== FACTORIAL (NON-TAIL) ==========
    // Time: O(n), Space: O(n) call stack
    public static int factorialNonTail(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorialNonTail(n - 1);
    }

    // ========== FACTORIAL (TAIL, WITH ACCUMULATOR) ==========
    // The multiplication happens before the recursive call,
    // so nothing remains to do when the call returns.
    public static int factorialTail(int n) {
        return helper(n, 1);
    }

    private static int helper(int n, int answer) {
        if (n == 1) {
            return answer;
        }
        return helper(n - 1, answer * n);
    }

    // ========== PRINT 1 TO N ==========
    // Printing happens before the recursive call, so output goes 1, 2, ..., n.
    public static void printOneToN(int n, int i) {
        if (i > n) {
            return;
        }
        System.out.print(i);
        printOneToN(n, i + 1);
    }

    // ========== PRINT N TO 1 ==========
    // Printing happens before the recursive call, and n decreases, so output goes n, ..., 1.
    public static void printNtoOne(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n);
        printNtoOne(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("factorialNonTail(5) = " + factorialNonTail(5));
        System.out.println("factorialTail(5)    = " + factorialTail(5));

        System.out.print("printOneToN(4, 1)   = ");
        printOneToN(4, 1);
        System.out.println();

        System.out.print("printNtoOne(4)      = ");
        printNtoOne(4);
        System.out.println();
    }
}
