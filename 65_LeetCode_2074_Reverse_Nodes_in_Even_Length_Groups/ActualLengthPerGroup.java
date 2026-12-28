/**
 * LeetCode 2074 - Reverse Nodes in Even Length Groups
 * Approach 2 (bonus): Measure the real size of each group before deciding.
 *
 * Concept:
 *   For every group, look ahead up to groupNumber nodes to learn how many
 *   nodes it really has. Reverse it only if that real size is even. This
 *   removes the need for a fix-up step after the loop.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac ActualLengthPerGroup.java
 *   java ActualLengthPerGroup
 */
public class ActualLengthPerGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
        }
    }

    public static ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode before = head; // last node of the previous group; group 1 is a single node
        int groupNumber = 2;

        while (before.next != null) {
            int count = 0;
            ListNode node = before.next;
            while (node != null && count < groupNumber) {
                node = node.next;
                count++;
            }

            if (count % 2 == 0) {
                before = reverse(before, count);
            } else {
                for (int i = 0; i < count; i++) {
                    before = before.next;
                }
            }
            groupNumber++;
        }
        return head;
    }

    /**
     * Reverses the n nodes that follow {@code before}, re-links both ends and
     * returns the new tail of that block (the old first node).
     */
    private static ListNode reverse(ListNode before, int n) {
        ListNode first = before.next;
        ListNode previous = null;
        ListNode current = first;
        while (current != null && n > 0) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
            n--;
        }
        before.next = previous;
        first.next = current;
        return first;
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
                {5, 2, 6, 3, 9, 1, 7, 3, 8, 4},
                {1, 1, 0, 6},
                {1, 1, 0, 6, 5},
                {2, 1},
                {1, 2, 3, 4, 5},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        };
        for (int[] values : lists) {
            printList(reverseEvenLengthGroups(buildList(values)));
        }
        // Expected output:
        // 5 6 2 3 9 1 4 8 3 7
        // 1 0 1 6
        // 1 0 1 5 6
        // 2 1
        // 1 3 2 5 4
        // 1 3 2 4 5 6 10 9 8 7
    }
}

