/**
 * LeetCode 234 - Palindrome Linked List (Combined Demo)
 *
 * Runs both approaches on the same inputs:
 *   1. Find middle + reverse second half  -> O(n) time, O(1) space
 *   2. Recursion with a front pointer     -> O(n) time, O(n) space
 *
 * Run:
 *   javac PalindromeLinkedList.java
 *   java PalindromeLinkedList
 */
public class PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // ========== APPROACH 1: REVERSE SECOND HALF ==========
    public static boolean isPalindromeReverse(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode current = slow.next;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        while (prev != null) {
            if (head.val != prev.val) {
                return false;
            }
            prev = prev.next;
            head = head.next;
        }
        return true;
    }

    // ========== APPROACH 2: RECURSION ==========
    private static ListNode left;

    public static boolean isPalindromeRecursive(ListNode head) {
        left = head;
        return helper(head);
    }

    private static boolean helper(ListNode node) {
        if (node == null) {
            return true;
        }
        boolean smallAnswer = helper(node.next);
        if (!smallAnswer) {
            return false;
        }
        if (left.val != node.val) {
            return false;
        }
        left = left.next;
        return true;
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
        int[][] tests = {{1, 2, 2, 1}, {1, 2}, {1, 2, 3, 2, 1}, {1, 2, 3, 4}, {1}};
        for (int[] t : tests) {
            boolean a = isPalindromeReverse(buildList(t));
            boolean b = isPalindromeRecursive(buildList(t));
            System.out.println(java.util.Arrays.toString(t) + " -> reverse: " + a + ", recursive: " + b);
        }
        // [1, 2, 2, 1] -> reverse: true, recursive: true
        // [1, 2] -> reverse: false, recursive: false
        // [1, 2, 3, 2, 1] -> reverse: true, recursive: true
        // [1, 2, 3, 4] -> reverse: false, recursive: false
        // [1] -> reverse: true, recursive: true
    }
}

