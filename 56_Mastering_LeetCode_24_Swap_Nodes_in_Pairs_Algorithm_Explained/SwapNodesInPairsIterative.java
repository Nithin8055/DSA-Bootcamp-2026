/**
 * LeetCode 24 - Swap Nodes in Pairs (Iterative Approach)
 *
 * Concept: Walk the list two nodes at a time with previous (first node of
 * the pair) and current (second node). The second node of the first pair is
 * the new head. For each pair, flip current.next to previous, then link
 * previous to the following pair's second node, or to whatever remains if
 * fewer than two nodes are left (odd length).
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac SwapNodesInPairsIterative.java
 *   java SwapNodesInPairsIterative
 */
public class SwapNodesInPairsIterative {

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

