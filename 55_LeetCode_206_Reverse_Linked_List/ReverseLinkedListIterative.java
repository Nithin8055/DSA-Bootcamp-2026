/**
 * LeetCode 206 - Reverse Linked List (Iterative Approach)
 *
 * Concept: Walk the list with three pointers - previous, current and next.
 * Save current.next, flip current.next to previous, then advance both
 * previous and current. When current becomes null, previous is the new head.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac ReverseLinkedListIterative.java
 *   java ReverseLinkedListIterative
 */
public class ReverseLinkedListIterative {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode reverseList(ListNode head) {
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

    private static void printList(ListNode node) {
        if (node == null) {
            System.out.println("(empty)");
            return;
        }
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            if (node.next != null) {
                sb.append(" ");
            }
            node = node.next;
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        printList(reverseList(buildList(new int[]{1, 2, 3}))); // 3 2 1
        printList(reverseList(buildList(new int[]{1, 2})));    // 2 1
        printList(reverseList(buildList(new int[]{1})));       // 1
        printList(reverseList(buildList(new int[]{})));        // (empty)
    }
}

