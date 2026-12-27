/**
 * LeetCode 203 - Remove Linked List Elements
 *
 * Given the head of a linked list and an integer val, remove all nodes whose
 * value equals val and return the new head.
 *
 * This file contains both approaches discussed in the guide:
 *  1. Previous / current pointers (as in Remove Duplicates from Sorted List II)
 *  2. Dummy node (avoids the special case for removing the head)
 *
 * Complexity: Time O(n), Space O(1) for both.
 *
 * Run:
 *   javac RemoveLinkedListElements.java
 *   java RemoveLinkedListElements
 */
public class RemoveLinkedListElements {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode removeElementsPreviousCurrent(ListNode head, int val) {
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

    public static ListNode removeElementsDummyNode(ListNode head, int val) {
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

    private static String listToString(ListNode node) {
        if (node == null) {
            return "(empty)";
        }
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            if (node.next != null) {
                sb.append(" ");
            }
            node = node.next;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int[][] lists = {
                {1, 2, 6, 3, 4, 5, 6},
                {},
                {7, 7, 7, 7},
                {1, 2, 3},
                {6, 1, 2},
                {1, 2, 2, 1}
        };
        int[] vals = {6, 1, 7, 4, 6, 2};

        for (int i = 0; i < lists.length; i++) {
            String viaPreviousCurrent =
                    listToString(removeElementsPreviousCurrent(buildList(lists[i]), vals[i]));
            String viaDummy =
                    listToString(removeElementsDummyNode(buildList(lists[i]), vals[i]));
            assert viaPreviousCurrent.equals(viaDummy) : "Mismatch between approaches!";
            System.out.println(viaPreviousCurrent);
        }
    }
}

