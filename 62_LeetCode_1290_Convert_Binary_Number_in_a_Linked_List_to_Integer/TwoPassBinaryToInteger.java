/**
 * LeetCode 1290 - Convert Binary Number in a Linked List to Integer (Two-Pass Approach)
 *
 * Concept: The head is the most significant bit. First traverse to find the
 * length n, then traverse again; the node at index i contributes
 * value * 2^(n - 1 - i).
 *
 * Complexity: Time O(n) (two traversals), Space O(1).
 *
 * Run:
 *   javac TwoPassBinaryToInteger.java
 *   java TwoPassBinaryToInteger
 */
public class TwoPassBinaryToInteger {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static int getDecimalValue(ListNode head) {
        // Pass 1: find the length
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }

        // Pass 2: add val * 2^(power) with power starting at length - 1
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

