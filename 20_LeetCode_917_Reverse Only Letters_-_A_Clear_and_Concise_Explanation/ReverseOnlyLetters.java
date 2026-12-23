/**
 * LeetCode 917: Reverse Only Letters.
 *
 * Given a string s, reverse the string according to the following rules:
 *   - All the characters that are not English letters remain in the
 *     same position.
 *   - All the English letters (lowercase or uppercase) should be
 *     reversed.
 *
 * Return s after reversing it.
 *
 * Example:
 *   s = "ab-cd"              -> "dc-ba"
 *   s = "a-bC-dEf-ghIj"      -> "j-Ih-gfE-dCba"
 *   s = "Test1ng-Leet=code-Q!" -> "Qedo1ct-eeLg=ntse-T!"
 *
 * Approach - two pointers:
 *   Convert the string to a char array (strings are immutable in Java,
 *   so in-place swapping needs a mutable array). Keep a pointer i
 *   starting at the front and a pointer j starting at the back.
 *   While i < j:
 *     - If s[i] is not an English letter, it must stay put - advance i
 *       and re-check (no swap yet).
 *     - If s[j] is not an English letter, it must stay put - retreat j
 *       and re-check (no swap yet).
 *     - Once BOTH s[i] and s[j] are English letters, swap them, then
 *       advance i and retreat j together.
 *
 * Checking "is this an English letter?" uses the fact that every
 * character has a numeric ASCII value: uppercase letters are 65-90
 * ('A'-'Z'), lowercase letters are 97-122 ('a'-'z'). Anything outside
 * both ranges (digits, punctuation, symbols) is left untouched.
 *
 * BEST/AVERAGE/WORST CASE: O(n) time - i and j each move toward the
 * middle at most n times in total across the whole run (never O(n^2)
 * despite the nested while loops, since every position is visited a
 * bounded number of times). O(n) space for the char array copy of s
 * (strings themselves cannot be mutated in place in Java).
 *
 * Run: javac ReverseOnlyLetters.java && java ReverseOnlyLetters
 */
public class ReverseOnlyLetters {

    // ========== TWO POINTERS ==========
    private static String reverseOnlyLetters(String s) {
        char[] arr = s.toCharArray();
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            if (!isEnglishLetter(arr[i])) {
                i++;
            } else if (!isEnglishLetter(arr[j])) {
                j--;
            } else {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }

        return new String(arr);
    }

    // A character is an English letter if its ASCII value falls in
    // 'A'-'Z' (65-90) or 'a'-'z' (97-122).
    private static boolean isEnglishLetter(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    public static void main(String[] args) {
        String s1 = "ab-cd";
        System.out.println("s1 = \"" + s1 + "\"");
        System.out.println("reverseOnlyLetters(s1) = \"" + reverseOnlyLetters(s1) + "\"");

        String s2 = "a-bC-dEf-ghIj";
        System.out.println("s2 = \"" + s2 + "\"");
        System.out.println("reverseOnlyLetters(s2) = \"" + reverseOnlyLetters(s2) + "\"");

        String s3 = "Test1ng-Leet=code-Q!";
        System.out.println("s3 = \"" + s3 + "\"");
        System.out.println("reverseOnlyLetters(s3) = \"" + reverseOnlyLetters(s3) + "\"");
    }
}
