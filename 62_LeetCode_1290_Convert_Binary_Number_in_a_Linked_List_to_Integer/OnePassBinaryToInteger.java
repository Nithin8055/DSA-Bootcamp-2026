/**
 * LeetCode 1290 - Convert Binary Number in a Linked List to Integer (One-Pass Approach)
 *
 * Concept: Keep a running result. For every new node, the old result is
 * shifted one position left (multiply by 2) and the new bit is added:
 *   result = result * 2 + head.val
 * No length is needed and no extra pointer is required; head itself moves.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac OnePassBinaryToInteger.java
 *   java OnePassBinaryToInteger
 */
public class OnePassBinaryToInteger {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static int getDecimalValue(ListNode head) {
        int result = 0;
        while (head != null) {
            result = result * 2 + head.val; // shift old answer, add new bit (2^0 * val)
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
        System.out.println(getDecimalValue(buildList(new int[]{1, 0, 1})));       // 5
        System.out.println(getDecimalValue(buildList(new int[]{0})));             // 0
        System.out.println(getDecimalValue(buildList(new int[]{1})));             // 1
        System.out.println(getDecimalValue(buildList(new int[]{1, 1, 1, 1})));    // 15
        System.out.println(getDecimalValue(buildList(new int[]{1, 0, 0, 1, 0}))); // 18
    }
}

