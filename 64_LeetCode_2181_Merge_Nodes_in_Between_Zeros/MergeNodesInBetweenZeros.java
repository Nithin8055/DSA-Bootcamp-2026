/**
 * LeetCode 2181 - Merge Nodes in Between Zeros (Combined Demo)
 *
 * The list is split into groups by 0s (the first and last nodes are always 0).
 * For every group between two zeros, sum the non-zero values and output that
 * sum as a single node. The sums are written in-place by reusing the first
 * zero node of each group as the "result" node, so no new list is allocated.
 *
 * Complexity: Time O(n), Space O(1) (excluding the output list itself).
 *
 * Run:
 *   javac MergeNodesInBetweenZeros.java
 *   java MergeNodesInBetweenZeros
 */
public class MergeNodesInBetweenZeros {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // ========== IN-PLACE ONE PASS ==========
    public static ListNode mergeNodes(ListNode head) {
        ListNode current = head.next; // skip the leading zero
        ListNode tail = head;         // where we write the next sum
        int sum = 0;

        while (current != null) {
            if (current.val == 0) {
                tail.val = sum;
                sum = 0;
                if (current.next != null) {
                    tail = tail.next;
                }
            } else {
                sum += current.val;
            }
            current = current.next;
        }

        tail.next = null;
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
                {0, 3, 1, 0, 4, 5, 2, 0},
                {0, 1, 0, 3, 0, 2, 2, 0}
        };

        for (int[] values : lists) {
            printList(mergeNodes(buildList(values)));
        }
        // Expected output:
        // 4 11
        // 1 3 4
    }
}

