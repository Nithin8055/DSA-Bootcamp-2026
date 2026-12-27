/**
 * LeetCode 2095 - Delete the Middle Node of a Linked List
 *
 * Given the head of a linked list, delete the middle node (index
 * floor(n / 2), 0-based) and return the head of the modified list.
 *
 * Uses slow/fast pointers plus a trailing pointer one step behind slow, so
 * the node before the middle is available when the traversal ends.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac DeleteMiddleNode.java
 *   java DeleteMiddleNode
 */
public class DeleteMiddleNode {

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
        int[][] tests = {
                {1, 3, 4, 7, 1, 2, 6},
                {1, 2, 3, 4},
                {2, 1},
                {1},
                {1, 2, 3, 4, 5}
        };
        for (int[] test : tests) {
            printList(deleteMiddle(buildList(test)));
        }
    }
}

