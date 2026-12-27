/**
 * LeetCode 24 - Swap Nodes in Pairs (Recursive Approach)
 *
 * Concept: Base case is an empty list or a single node. Otherwise save
 * newHead = head.next, recursively swap the list starting at the third node
 * and attach it after head, then point newHead back at head.
 *
 * Complexity: Time O(n), Space O(n) (recursion call stack).
 *
 * Run:
 *   javac SwapNodesInPairsRecursive.java
 *   java SwapNodesInPairsRecursive
 */
public class SwapNodesInPairsRecursive {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = head.next;
        head.next = swapPairs(head.next.next);
        newHead.next = head;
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
        printList(swapPairs(buildList(new int[]{1, 2, 3, 4})));       // 2 1 4 3
        printList(swapPairs(buildList(new int[]{})));                 // (empty)
        printList(swapPairs(buildList(new int[]{1})));                // 1
        printList(swapPairs(buildList(new int[]{1, 2, 3})));          // 2 1 3
        printList(swapPairs(buildList(new int[]{1, 2, 3, 4, 5, 6}))); // 2 1 4 3 6 5
    }
}

