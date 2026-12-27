/**
 * LeetCode 1394 - Find Lucky Integer in an Array (Count Array + Reverse Scan)
 *
 * Concept: arr values are bounded (1 <= arr[i] <= 500), so use a fixed-size
 * array indexed directly by value instead of a HashMap. Fill count[v] with
 * the frequency of value v, then scan from the largest possible value (500)
 * down to 1. The first index i where count[i] == i is the answer, and it
 * is guaranteed to be the LARGEST lucky integer because the scan starts
 * from the top.
 *
 * Complexity: Time O(n + k) where k = 500 (fixed), Space O(k).
 *
 * Run:
 *   javac FindLuckyIntegerCountArray.java
 *   java FindLuckyIntegerCountArray
 */
public class FindLuckyIntegerCountArray {

    public static int findLucky(int[] arr) {
        int[] count = new int[501]; // 1 <= arr[i] <= 500
        for (int x : arr) {
            count[x]++;
        }

        for (int i = count.length - 1; i > 0; i--) {
            if (count[i] == i) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(findLucky(new int[]{2, 2, 3, 4}));             // 2
        System.out.println(findLucky(new int[]{1, 2, 2, 3, 3, 3}));       // 3
        System.out.println(findLucky(new int[]{2, 2, 2, 3, 3}));          // -1
    }
}

