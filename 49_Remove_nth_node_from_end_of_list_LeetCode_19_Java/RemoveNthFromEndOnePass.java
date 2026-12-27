/**
 * LeetCode 19 - Remove Nth Node From End of List (One-Pass Fast/Slow Pointer)
 *
 * Concept: Advance the fast pointer n steps ahead first, then move slow and
 * fast together, one step at a time, until fast reaches the last node. Since
 * the gap between slow and fast stays fixed at n nodes, slow ends up exactly
 * at the node before the one to delete. If fast falls off the list right
 * after the head start, the head node itself must be removed.
 *
 * Complexity: Time O(len), Space O(1).
 *
 * Run:
 *   javac RemoveNthFromEndOnePass.java
 *   java RemoveNthFromEndOnePass
 */
public class RemoveNthFromEndOnePass {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head;
        ListNode fast = head;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        if (fast == null) {
            // The node to remove is the head itself.
            return head.next;
        }

        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;
        return head;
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

    private static void printFrom(ListNode node) {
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
        printFrom(removeNthFromEnd(buildList(new int[]{1, 2, 3, 4, 5}), 2)); // 1 2 3 5
        printFrom(removeNthFromEnd(buildList(new int[]{1}), 1));             // (empty)
        printFrom(removeNthFromEnd(buildList(new int[]{1, 2}), 2));          // 2
    }
}

