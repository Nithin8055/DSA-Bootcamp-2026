/**
 * LeetCode 2074 - Reverse Nodes in Even Length Groups (Combined Demo)
 *
 * The list is split into groups of sizes 1, 2, 3, 4, ... (the last group may be
 * shorter). Every group whose REAL size is even is reversed in place.
 *
 * Two approaches are run side by side:
 *   1. Group-number rule + fix-up of the last group
 *   2. Measure the real size of each group before deciding
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac ReverseNodesInEvenLengthGroups.java
 *   java ReverseNodesInEvenLengthGroups
 */
public class ReverseNodesInEvenLengthGroups {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
        }
    }

    // ========== APPROACH 1: GROUP NUMBER + FIX-UP ==========
    public static ListNode groupNumberFixup(ListNode head) {
        int groupNumber = 0;
        ListNode current = head;
        ListNode lastOfPreviousGroup = null;
        ListNode beforeLastGroup = null;
        int elementsInPreviousGroup = 0;

        while (current != null) {
            groupNumber++;
            beforeLastGroup = lastOfPreviousGroup;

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
            current = node;
        }

        boolean reversedByRule = groupNumber % 2 == 0;
        boolean shouldReverse = elementsInPreviousGroup % 2 == 0;
        if (reversedByRule != shouldReverse) {
            reverse(beforeLastGroup, elementsInPreviousGroup);
        }
        return head;
    }

    // ========== APPROACH 2: ACTUAL LENGTH PER GROUP ==========
    public static ListNode actualLengthPerGroup(ListNode head) {
        ListNode before = head;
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

    private static String listToString(ListNode node) {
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
        int[][] lists = {
                {5, 2, 6, 3, 9, 1, 7, 3, 8, 4},
                {1, 1, 0, 6},
                {1, 1, 0, 6, 5},
                {2, 1},
                {1, 2, 3, 4, 5},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        };

        for (int[] values : lists) {
            String first = listToString(groupNumberFixup(buildList(values)));
            String second = listToString(actualLengthPerGroup(buildList(values)));
            System.out.println(first);
            if (!first.equals(second)) {
                System.out.println("MISMATCH: " + second);
            }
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

