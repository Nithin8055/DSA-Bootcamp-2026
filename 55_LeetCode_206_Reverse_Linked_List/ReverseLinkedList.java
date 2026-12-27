/**
 * LeetCode 206 - Reverse Linked List
 *
 * Given the head of a singly linked list, reverse the list and return the
 * new head. Reversal flips the direction of the links, not the values.
 *
 * This file contains both approaches discussed in the guide:
 *  1. Iterative with three pointers (O(n) time, O(1) space)
 *  2. Recursive (O(n) time, O(n) stack space)
 *
 * Run:
 *   javac ReverseLinkedList.java
 *   java ReverseLinkedList
 */
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode reverseListIterative(ListNode head) {
        ListNode current = head;
        ListNode previous = null;

        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    private static ListNode buildList(int[] values) {
        if (values.length == 0) {
            return null;
        }
        ListNode head = new ListNode(values[0]);
        ListNode curr = head;
        for (int i = 1; i < values.length; i++) {
            curr.next = new ListNode(values[i]);
            curr = curr.next;
        }
        return head;
    }

    private static String listToString(ListNode node) {
        if (node == null) {
            return "(empty)";
        }
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            if (node.next != null) {
                sb.append(" ");
            }
            node = node.next;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int[][] tests = {{1, 2, 3}, {1, 2}, {1}, {}};
        for (int[] test : tests) {
            String viaIterative = listToString(reverseListIterative(buildList(test)));
            String viaRecursive = listToString(reverseListRecursive(buildList(test)));
            assert viaIterative.equals(viaRecursive) : "Mismatch between approaches!";
            System.out.println(viaIterative);
        }
    }
}

