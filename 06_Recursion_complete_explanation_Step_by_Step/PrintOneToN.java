/**
 * Print numbers from 1 to N using recursion.
 *
 * Printing happens before the recursive call (on the way down), so the
 * output is produced in increasing order: 1, 2, 3, ..., n.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time, O(n) space (call stack depth)
 *
 * Run: javac PrintOneToN.java && java PrintOneToN
 */
public class PrintOneToN {

    // ========== PRINT 1 TO N ==========
    public static void printOneToN(int n, int i) {
        // Base case: stop once i goes past n
        if (i > n) {
            return;
        }
        // Print before recursing: output goes 1, 2, ..., n
        System.out.print(i);
        printOneToN(n, i + 1);
    }

    public static void main(String[] args) {
        System.out.print("printOneToN(4, 1) = ");
        printOneToN(4, 1);
        System.out.println();
    }
}
