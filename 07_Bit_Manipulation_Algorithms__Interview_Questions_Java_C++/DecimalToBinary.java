/**
 * Decimal to binary conversion using repeated division by 2.
 *
 * Repeatedly take n % 2 (the last bit), then n / 2. The bits come out
 * least significant first, so they are reversed at the end.
 *
 * BEST/AVERAGE/WORST CASE: O(log n) time, O(log n) space
 *
 * Run: javac DecimalToBinary.java && java DecimalToBinary
 */
public class DecimalToBinary {

    // ========== DECIMAL -> BINARY ==========
    private static String decimalToBinary(int n) {
        if (n == 0) {
            return "0";
        }
        StringBuilder res = new StringBuilder();
        while (n > 0) {
            res.append(n % 2);   // last bit first
            n = n / 2;
        }
        return res.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println("Binary of 17 is " + decimalToBinary(17));
    }
}
