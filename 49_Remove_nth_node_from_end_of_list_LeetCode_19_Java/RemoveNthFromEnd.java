/**
 * LeetCode 19 - Remove Nth Node From End of List
 *
 * Given the head of a linked list, remove the nth node from the end of the
 * list and return its head. Solved in a single pass using the fast/slow
 * pointer technique described in the guide: fast gets an n-step head start,
 * then both pointers move together until fast reaches the last node.
 *
 * Complexity: Time O(len), Space O(1).
 *
 * Run:
 *   javac RemoveNthFromEnd.java
 *   java RemoveNthFromEnd
 */
public class RemoveNthFromEnd {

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

