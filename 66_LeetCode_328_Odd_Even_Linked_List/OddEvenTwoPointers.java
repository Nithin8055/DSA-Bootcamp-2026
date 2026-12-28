/**
 * LeetCode 328 - Odd Even Linked List
 * Approach: Two pointers (odd / even) splitting and re-joining the list in place.
 *
 * Concept:
 *   odd walks positions 1, 3, 5, ...; even walks positions 2, 4, 6, ...
 *   Each iteration makes odd skip the even node and even skip the odd node.
 *   Finally the saved head of the even chain is attached after the last odd node.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac OddEvenTwoPointers.java
 *   java OddEvenTwoPointers
 */
public class OddEvenTwoPointers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
        }
    }

    public static ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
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
                {1, 2, 3, 4, 5},
                {2, 1, 3, 5, 6, 4, 7},
                {1, 2, 3, 4, 5, 6},
                {1, 2},
                {1}
        };
        for (int[] values : lists) {
            printList(oddEvenList(buildList(values)));
        }
        // Expected output:
        // 1 3 5 2 4
        // 2 3 6 7 1 5 4
        // 1 3 5 2 4 6
        // 1 2
        // 1
    }
}

