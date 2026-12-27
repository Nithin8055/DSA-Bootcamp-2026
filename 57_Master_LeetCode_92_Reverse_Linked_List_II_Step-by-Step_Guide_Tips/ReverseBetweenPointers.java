/**
 * LeetCode 92 - Reverse Linked List II (One-Pass Pointer Approach)
 *
 * Concept: Walk to the node at position left (1-indexed), saving the node
 * before the window (pointerToStart) and the first window node (start).
 * Reverse exactly right - left + 1 nodes with the standard previous /
 * current / next technique, then reconnect: pointerToStart (or head) points
 * to the new front of the reversed section, and start (now the tail) points
 * to the first node after the window.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac ReverseBetweenPointers.java
 *   java ReverseBetweenPointers
 */
public class ReverseBetweenPointers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || head.next == null || left == right) {
            return head;
        }

        ListNode current = head;
        ListNode previous = null;

        // Walk to the first node of the window (position left).
        for (int i = 1; i < left && current != null; i++) {
            previous = current;
            current = current.next;
        }

        ListNode pointerToStart = previous; // node before the window (or null)
        ListNode start = current;           // first node of the window
        previous = null;

        // Reverse exactly (right - left + 1) nodes.
        for (int i = 0; i < right - left + 1 && current != null; i++) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        // Reconnect the reversed section.
        if (pointerToStart != null) {
            pointerToStart.next = previous;
        } else {
            head = previous;
        }
        start.next = current;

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
        printList(reverseBetween(buildList(new int[]{1, 2, 3, 4, 5}), 2, 4)); // 1 4 3 2 5
        printList(reverseBetween(buildList(new int[]{5}), 1, 1));              // 5
        printList(reverseBetween(buildList(new int[]{1, 2, 3, 4, 5}), 1, 4)); // 4 3 2 1 5
        printList(reverseBetween(buildList(new int[]{1, 2, 3, 4, 5}), 1, 5)); // 5 4 3 2 1
        printList(reverseBetween(buildList(new int[]{3, 5}), 1, 2));           // 5 3
        printList(reverseBetween(buildList(new int[]{1, 2, 3, 4, 5}), 3, 5)); // 1 2 5 4 3
    }
}

