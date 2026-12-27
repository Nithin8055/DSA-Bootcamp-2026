/**
 * LeetCode 24 - Swap Nodes in Pairs
 *
 * Given a linked list, swap every two adjacent nodes and return its head,
 * without modifying node values (only the links change).
 *
 * This file contains both approaches discussed in the guide:
 *  1. Recursive (O(n) time, O(n) stack space)
 *  2. Iterative with previous/current pointers (O(n) time, O(1) space)
 *
 * Run:
 *   javac SwapNodesInPairs.java
 *   java SwapNodesInPairs
 */
public class SwapNodesInPairs {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode swapPairsRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode newHead = head.next;
        head.next = swapPairsRecursive(head.next.next);
        newHead.next = head;
        return newHead;
    }

    public static ListNode swapPairsIterative(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode previous = head;
        ListNode current = head.next;
        head = current;

        while (current != null) {
            ListNode nextPair = current.next;
            current.next = previous;

            if (nextPair == null || nextPair.next == null) {
                previous.next = nextPair;
                break;
            }

            previous.next = nextPair.next;
            previous = nextPair;
            current = nextPair.next;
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
        int[][] tests = {
                {1, 2, 3, 4},
                {},
                {1},
                {1, 2, 3},
                {1, 2, 3, 4, 5, 6}
        };
        for (int[] test : tests) {
            String viaRecursive = listToString(swapPairsRecursive(buildList(test)));
            String viaIterative = listToString(swapPairsIterative(buildList(test)));
            assert viaRecursive.equals(viaIterative) : "Mismatch between approaches!";
            System.out.println(viaRecursive);
        }
    }
}

