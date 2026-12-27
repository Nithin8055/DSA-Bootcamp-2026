/**
 * LeetCode 82 - Remove Duplicates from Sorted List II
 *
 * Given the head of a sorted linked list, delete every node whose value
 * appears more than once, leaving only distinct values from the original
 * list. Because the list is sorted, duplicates are adjacent, so one pass
 * with previous / current pointers is enough.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac RemoveDuplicatesFromSortedListII.java
 *   java RemoveDuplicatesFromSortedListII
 */
public class RemoveDuplicatesFromSortedListII {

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
        int[][] tests = {
                {1, 2, 3, 3, 4, 4, 5},
                {1, 1, 1, 2, 3},
                {1, 1},
                {1, 2, 3},
                {1, 1, 2, 2},
                {1, 2, 2}
        };
        for (int[] test : tests) {
            printList(deleteDuplicates(buildList(test)));
        }
    }
}

