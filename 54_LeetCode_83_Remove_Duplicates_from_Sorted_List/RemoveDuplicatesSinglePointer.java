/**
 * LeetCode 83 - Remove Duplicates from Sorted List (Single Pointer Approach)
 *
 * Concept: In a sorted list, duplicates are adjacent. Walk with one pointer;
 * if current.val equals current.next.val, unlink the next node (and stay on
 * current to catch longer runs); otherwise advance.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac RemoveDuplicatesSinglePointer.java
 *   java RemoveDuplicatesSinglePointer
 */
public class RemoveDuplicatesSinglePointer {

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
        printList(deleteDuplicates(buildList(new int[]{1, 1, 2})));          // 1 2
        printList(deleteDuplicates(buildList(new int[]{1, 1, 2, 3, 3})));    // 1 2 3
    }
}

