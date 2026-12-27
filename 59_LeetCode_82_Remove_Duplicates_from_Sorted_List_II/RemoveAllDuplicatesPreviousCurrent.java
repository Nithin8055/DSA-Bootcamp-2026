/**
 * LeetCode 82 - Remove Duplicates from Sorted List II
 * (Previous / Current Pointer Approach)
 *
 * Concept: In a sorted list, equal values are adjacent. Keep previous as the
 * last node known to be kept. When current starts a run of duplicates, skip
 * the whole run and link previous.next to the first node after it (or move
 * head if the run was at the front). Otherwise the node is unique, so advance
 * previous and current together.
 *
 * Complexity: Time O(n) (each node visited once), Space O(1).
 *
 * Run:
 *   javac RemoveAllDuplicatesPreviousCurrent.java
 *   java RemoveAllDuplicatesPreviousCurrent
 */
public class RemoveAllDuplicatesPreviousCurrent {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        ListNode previous = null;

        while (current != null) {
            if (current.next != null && current.val == current.next.val) {
                int val = current.val;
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
        printList(deleteDuplicates(buildList(new int[]{1, 2, 3, 3, 4, 4, 5}))); // 1 2 5
        printList(deleteDuplicates(buildList(new int[]{1, 1, 1, 2, 3})));       // 2 3
        printList(deleteDuplicates(buildList(new int[]{1, 1})));                // (empty)
        printList(deleteDuplicates(buildList(new int[]{1, 2, 3})));             // 1 2 3
        printList(deleteDuplicates(buildList(new int[]{1, 1, 2, 2})));          // (empty)
        printList(deleteDuplicates(buildList(new int[]{1, 2, 2})));             // 1
    }
}

