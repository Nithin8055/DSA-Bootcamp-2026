/**
 * LeetCode 328 - Odd Even Linked List (Combined Demo)
 *
 * Group all nodes at odd positions (1st, 3rd, 5th, ...) first, followed by all
 * nodes at even positions (2nd, 4th, ...), keeping the relative order inside
 * each group. Two pointers, one walking the odd positions and one walking the
 * even positions, rebuild the links in place.
 *
 * Complexity: Time O(n), Space O(1)
 *
 * Run:
 *   javac OddEvenLinkedList.java
 *   java OddEvenLinkedList
 */
public class OddEvenLinkedList {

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
        ListNode evenHead = even; // remember where the even chain starts

        while (even != null && even.next != null) {
            odd.next = even.next;  // odd skips over the even node
            odd = odd.next;
            even.next = odd.next;  // even skips over the odd node
            even = even.next;
        }

        odd.next = evenHead;       // attach the even chain after the odd chain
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

