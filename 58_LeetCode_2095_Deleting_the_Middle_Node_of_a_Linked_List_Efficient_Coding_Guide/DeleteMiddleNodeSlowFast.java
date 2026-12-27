/**
 * LeetCode 2095 - Delete the Middle Node of a Linked List
 * (Slow/Fast Pointer Approach)
 *
 * Concept: Move slow by one step and fast by two steps; keep a third
 * pointer (current) one step behind slow. When fast reaches the end, slow
 * is the middle node and current is the node before it, so
 * current.next = slow.next removes the middle. An empty or single-node
 * list returns null.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac DeleteMiddleNodeSlowFast.java
 *   java DeleteMiddleNodeSlowFast
 */
public class DeleteMiddleNodeSlowFast {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode current = null;

        while (fast != null && fast.next != null) {
            current = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        current.next = slow.next;
        return head;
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
        printList(deleteMiddle(buildList(new int[]{1, 3, 4, 7, 1, 2, 6}))); // 1 3 4 1 2 6
        printList(deleteMiddle(buildList(new int[]{1, 2, 3, 4})));          // 1 2 4
        printList(deleteMiddle(buildList(new int[]{2, 1})));                // 2
        printList(deleteMiddle(buildList(new int[]{1})));                   // (empty)
        printList(deleteMiddle(buildList(new int[]{1, 2, 3, 4, 5})));       // 1 2 4 5
    }
}

