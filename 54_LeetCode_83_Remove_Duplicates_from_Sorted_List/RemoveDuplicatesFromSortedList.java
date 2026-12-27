/**
 * LeetCode 83 - Remove Duplicates from Sorted List
 *
 * Given the head of a sorted linked list, delete all duplicates so each
 * element appears only once. Because the list is sorted, duplicates are
 * adjacent, so a single pointer pass is enough.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac RemoveDuplicatesFromSortedList.java
 *   java RemoveDuplicatesFromSortedList
 */
public class RemoveDuplicatesFromSortedList {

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

        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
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

    private static void printList(ListNode node) {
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
        int[][] tests = {{1, 1, 2}, {1, 1, 2, 3, 3}};
        for (int[] test : tests) {
            printList(deleteDuplicates(buildList(test)));
        }
    }
}

