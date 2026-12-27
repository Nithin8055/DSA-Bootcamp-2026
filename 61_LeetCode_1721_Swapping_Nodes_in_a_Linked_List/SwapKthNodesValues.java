/**
 * LeetCode 1721 - Swapping Nodes in a Linked List (One-Pass Approach)
 *
 * Concept: Only the values of the k-th node from the start and the k-th node
 * from the end are swapped; links never change. Move current k - 1 steps to
 * reach the k-th node from the start (saved as a). Then start b at head and
 * advance current and b together until current is the last node, so b is
 * the k-th node from the end. Swap a.val and b.val.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac SwapKthNodesValues.java
 *   java SwapKthNodesValues
 */
public class SwapKthNodesValues {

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
        printList(swapNodes(buildList(new int[]{1, 2, 3, 4, 5}), 2));                   // 1 4 3 2 5
        printList(swapNodes(buildList(new int[]{7, 9, 6, 6, 7, 8, 3, 0, 9, 5}), 5));    // 7 9 6 6 8 7 3 0 9 5
        printList(swapNodes(buildList(new int[]{1}), 1));                               // 1
        printList(swapNodes(buildList(new int[]{1, 2}), 1));                            // 2 1
        printList(swapNodes(buildList(new int[]{1, 2, 3}), 2));                         // 1 2 3
        printList(swapNodes(buildList(new int[]{1, 2, 3, 4, 5}), 1));                   // 5 2 3 4 1
    }
}

