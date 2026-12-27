/**
 * LeetCode 203 - Remove Linked List Elements (Dummy Node Approach)
 *
 * Concept: Put a dummy node in front of head and let previous start there.
 * While previous.next exists, unlink it if its value equals val (without
 * advancing previous), otherwise advance previous. The dummy node removes
 * the special case for deleting the head. Return dummy.next.
 *
 * Complexity: Time O(n), Space O(1) (one extra dummy node).
 *
 * Run:
 *   javac RemoveElementsDummyNode.java
 *   java RemoveElementsDummyNode
 */
public class RemoveElementsDummyNode {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previous = dummy;

        while (previous.next != null) {
            if (previous.next.val == val) {
                previous.next = previous.next.next;
            } else {
                previous = previous.next;
            }
        }
        return dummy.next;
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

