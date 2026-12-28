/**
 * LeetCode 2074 - Reverse Nodes in Even Length Groups
 * Approach 1: Group-number rule + fix-up of the last group (single pass).
 *
 * Concept:
 *   Groups have natural-number sizes 1, 2, 3, 4, ... so every group with an
 *   even group number "should" have an even length. Reverse the group whenever
 *   its group number is even. Only the LAST group can be shorter than its
 *   group number, so after the loop check whether its real size disagrees
 *   with its group number's parity and, if so, flip it once more.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac GroupNumberFixup.java
 *   java GroupNumberFixup
 */
public class GroupNumberFixup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
        }
    }

    public static ListNode reverseEvenLengthGroups(ListNode head) {
        int groupNumber = 0;
        ListNode current = head;
        ListNode lastOfPreviousGroup = null; // node just before the current group
        ListNode beforeLastGroup = null;     // node just before the final group
        int elementsInPreviousGroup = 0;     // real size of the most recent group

        while (current != null) {
            groupNumber++;
            beforeLastGroup = lastOfPreviousGroup;

            // Walk up to groupNumber nodes, counting how many really exist.
            int count = 0;
            ListNode lastInGroup = null;
            ListNode node = current;
            while (node != null && count < groupNumber) {
                lastInGroup = node;
                node = node.next;
                count++;
            }

            if (groupNumber % 2 == 0) {
                lastOfPreviousGroup = reverse(lastOfPreviousGroup, count);
            } else {
                lastOfPreviousGroup = lastInGroup;
            }

            elementsInPreviousGroup = count;
            current = node; // first node of the next group
        }

        // Fix-up: the last group may be shorter than its group number suggests.
        boolean reversedByRule = groupNumber % 2 == 0;
        boolean shouldReverse = elementsInPreviousGroup % 2 == 0;
        if (reversedByRule != shouldReverse) {
            reverse(beforeLastGroup, elementsInPreviousGroup);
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

