/**
 * LeetCode 92 - Reverse Linked List II
 *
 * Given the head of a singly linked list and two positions left and right
 * (1-indexed, left <= right), reverse the nodes from position left to
 * position right and return the resulting list.
 *
 * Solved in one pass: walk to the window, save the node before it and its
 * first node, reverse right - left + 1 nodes, then reconnect both ends.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac ReverseLinkedListII.java
 *   java ReverseLinkedListII
 */
public class ReverseLinkedListII {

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
        int[][] lists = {
                {1, 2, 3, 4, 5},
                {5},
                {1, 2, 3, 4, 5},
                {1, 2, 3, 4, 5},
                {3, 5},
                {1, 2, 3, 4, 5}
        };
        int[] lefts = {2, 1, 1, 1, 1, 3};
        int[] rights = {4, 1, 4, 5, 2, 5};

        for (int i = 0; i < lists.length; i++) {
            printList(reverseBetween(buildList(lists[i]), lefts[i], rights[i]));
        }
    }
}

