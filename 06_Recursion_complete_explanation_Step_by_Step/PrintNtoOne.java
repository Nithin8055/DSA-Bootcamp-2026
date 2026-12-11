/**
 * Print numbers from N down to 1 using recursion.
 *
 * Printing happens before the recursive call (on the way down), and n
 * decreases on each call, so the output is produced in decreasing
 * order: n, n-1, ..., 1.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(n) space (call stack depth)
 *
 * Run: javac PrintNtoOne.java && java PrintNtoOne
 */
public class PrintNtoOne {

    // ========== PRINT N TO 1 ==========
    public static void printNtoOne(int n) {
        // Base case: stop once n reaches 0
        if (n == 0) {
            return;
        }
        // Print before recursing: output goes n, n-1, ..., 1
        System.out.print(n);
        printNtoOne(n - 1);
    }

    public static void main(String[] args) {
        System.out.print("printNtoOne(4) = ");
        printNtoOne(4);
        System.out.println();
    }
}
