/**
 * LeetCode 203 - Remove Linked List Elements (Previous / Current Approach)
 *
 * Concept: Same technique as Remove Duplicates from Sorted List II, but the
 * value to remove is given. Keep previous as the last kept node. When
 * current.val equals val, skip every matching node and link previous.next to
 * the first non-matching node (or move head if the removal is at the front).
 * Otherwise advance previous and current together.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac RemoveElementsPreviousCurrent.java
 *   java RemoveElementsPreviousCurrent
 */
public class RemoveElementsPreviousCurrent {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode removeElements(ListNode head, int val) {
        ListNode current = head;
        ListNode previous = null;

        while (current != null) {
            if (current.val == val) {
                while (current != null && current.val == val) {
                    current = current.next;
                }
                if (previous != null) {
                    previous.next = current;
                } else {
                    head = current;
                }
            } else {
                previous = current;
                current = current.next;
            }
        }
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
        printList(removeElements(buildList(new int[]{1, 2, 6, 3, 4, 5, 6}), 6)); // 1 2 3 4 5
        printList(removeElements(buildList(new int[]{}), 1));                    // (empty)
        printList(removeElements(buildList(new int[]{7, 7, 7, 7}), 7));          // (empty)
        printList(removeElements(buildList(new int[]{1, 2, 3}), 4));             // 1 2 3
        printList(removeElements(buildList(new int[]{6, 1, 2}), 6));             // 1 2
        printList(removeElements(buildList(new int[]{1, 2, 2, 1}), 2));          // 1 1
    }
}

