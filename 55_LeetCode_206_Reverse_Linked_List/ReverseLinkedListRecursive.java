/**
 * LeetCode 206 - Reverse Linked List (Recursive Approach)
 *
 * Concept: Assume reverse(head.next) correctly reverses the rest of the
 * list and returns its new head. Then fix one link: head.next.next = head,
 * and set head.next = null to avoid a cycle. Base case: empty list or a
 * single node.
 *
 * Complexity: Time O(n), Space O(n) (recursion call stack).
 *
 * Run:
 *   javac ReverseLinkedListRecursive.java
 *   java ReverseLinkedListRecursive
 */
public class ReverseLinkedListRecursive {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = reverseList(head.next);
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

