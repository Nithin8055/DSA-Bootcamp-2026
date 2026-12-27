/**
 * LeetCode 1290 - Convert Binary Number in a Linked List to Integer (Combined Demo)
 *
 * Runs both approaches on the same inputs:
 *   1. Two-pass (length + powers of 2)
 *   2. One-pass (result = result * 2 + bit)
 *
 * Complexity: Time O(n), Space O(1) for both approaches.
 *
 * Run:
 *   javac ConvertBinaryLinkedListToInteger.java
 *   java ConvertBinaryLinkedListToInteger
 */
public class ConvertBinaryLinkedListToInteger {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // ========== APPROACH 1: TWO PASS ==========
    public static int getDecimalValueTwoPass(ListNode head) {
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }

        int power = length - 1;
        int result = 0;
        current = head;
        while (current != null) {
            result += current.val * (1 << power);
            power--;
            current = current.next;
        }
        return result;
    }

    // ========== APPROACH 2: ONE PASS ==========
    public static int getDecimalValueOnePass(ListNode head) {
        int result = 0;
        while (head != null) {
            result = result * 2 + head.val;
            head = head.next;
        }
        return result;
    }

    private static ListNode buildList(int[] values) {
        ListNode head = new ListNode(values[0]);
        ListNode curr = head;
        for (int i = 1; i < values.length; i++) {
            curr.next = new ListNode(values[i]);
            curr = curr.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[][] tests = {{1, 0, 1}, {0}, {1}, {1, 1, 1, 1}, {1, 0, 0, 1, 0}};
        for (int[] t : tests) {
            int two = getDecimalValueTwoPass(buildList(t));
            int one = getDecimalValueOnePass(buildList(t));
            System.out.println(java.util.Arrays.toString(t) + " -> two-pass: " + two + ", one-pass: " + one);
        }
        // [1, 0, 1] -> two-pass: 5, one-pass: 5
        // [0] -> two-pass: 0, one-pass: 0
        // [1] -> two-pass: 1, one-pass: 1
        // [1, 1, 1, 1] -> two-pass: 15, one-pass: 15
        // [1, 0, 0, 1, 0] -> two-pass: 18, one-pass: 18
    }
}

