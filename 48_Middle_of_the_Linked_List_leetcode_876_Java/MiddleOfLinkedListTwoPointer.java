/**
 * LeetCode 876 - Middle of the Linked List (Slow and Fast Pointer Approach)
 *
 * Concept: Use a slow pointer (1 step at a time) and a fast pointer (2 steps
 * at a time), both starting at head. When fast reaches the end of the list
 * (null, or its next is null), slow is exactly at the middle node. For an
 * even-length list, this naturally lands on the second of the two middle
 * nodes, as required by the problem.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac MiddleOfLinkedListTwoPointer.java
 *   java MiddleOfLinkedListTwoPointer
 */
public class MiddleOfLinkedListTwoPointer {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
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

    private static void printFrom(ListNode node) {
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
        printFrom(middleNode(buildList(new int[]{1, 2, 3, 4, 5})));       // 3 4 5
        printFrom(middleNode(buildList(new int[]{1, 2, 3, 4, 5, 6})));    // 4 5 6
        printFrom(middleNode(buildList(new int[]{1})));                   // 1
    }
}

