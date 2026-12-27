/**
 * LeetCode 876 - Middle of the Linked List
 *
 * Given the head of a singly linked list, return the middle node. If there
 * are two middle nodes (even-length list), return the second middle node.
 *
 * Uses the slow/fast two-pointer technique described in the guide:
 *  - slow moves 1 step, fast moves 2 steps.
 *  - When fast reaches the end, slow is at the middle.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac MiddleOfLinkedList.java
 *   java MiddleOfLinkedList
 */
public class MiddleOfLinkedList {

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

