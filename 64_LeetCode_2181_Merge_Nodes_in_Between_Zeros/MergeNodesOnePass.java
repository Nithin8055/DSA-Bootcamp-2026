/**
 * LeetCode 2181 - Merge Nodes in Between Zeros (Standalone: One Pass, In-Place)
 *
 * Concept: Walk the list starting from head.next (the first group's first
 * value, skipping the leading 0). Keep a running sum of values until a 0 is
 * hit - that 0 marks the end of a group. Instead of building a new list,
 * reuse the previous "tail" node (the zero node that starts the current
 * group) to store the sum, then advance tail to the zero node we just found
 * (which becomes the write-target for the next group). Finally, cut the list
 * off after the last written node.
 *
 * Complexity: Time O(n) - one traversal of the list.
 *             Space O(1) - no extra list is allocated, the input is reused.
 *
 * Run:
 *   javac MergeNodesOnePass.java
 *   java MergeNodesOnePass
 */
public class MergeNodesOnePass {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode mergeNodes(ListNode head) {
        ListNode current = head.next; // first value after the leading zero
        ListNode tail = head;         // node that will hold the next sum
        int sum = 0;

        while (current != null) {
            if (current.val == 0) {
                // group finished: write the sum into tail, reset, move tail on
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

        tail.next = null; // drop everything after the last written node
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
        printList(mergeNodes(buildList(new int[]{0, 3, 1, 0, 4, 5, 2, 0}))); // 4 11
        printList(mergeNodes(buildList(new int[]{0, 1, 0, 3, 0, 2, 2, 0})));  // 1 3 4
    }
}

