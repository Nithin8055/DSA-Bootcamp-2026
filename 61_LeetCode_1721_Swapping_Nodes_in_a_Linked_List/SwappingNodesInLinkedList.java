/**
 * LeetCode 1721 - Swapping Nodes in a Linked List
 *
 * Given the head of a linked list and an integer k, return the head after
 * swapping the values of the k-th node from the beginning and the k-th node
 * from the end (1-indexed).
 *
 * Solved in one pass: reach the k-th node from the start, then use a second
 * pointer that trails by k - 1 nodes to find the k-th node from the end.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac SwappingNodesInLinkedList.java
 *   java SwappingNodesInLinkedList
 */
public class SwappingNodesInLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode swapNodes(ListNode head, int k) {
        ListNode current = head;
        for (int i = 1; i < k; i++) {
            current = current.next;
        }

        ListNode a = current; // k-th node from the start
        ListNode b = head;    // will become the k-th node from the end

        while (current.next != null) {
            current = current.next;
            b = b.next;
        }

        int temp = a.val;
        a.val = b.val;
        b.val = temp;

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
        int[][] lists = {
                {1, 2, 3, 4, 5},
                {7, 9, 6, 6, 7, 8, 3, 0, 9, 5},
                {1},
                {1, 2},
                {1, 2, 3},
                {1, 2, 3, 4, 5}
        };
        int[] ks = {2, 5, 1, 1, 2, 1};

        for (int i = 0; i < lists.length; i++) {
            printList(swapNodes(buildList(lists[i]), ks[i]));
        }
    }
}

