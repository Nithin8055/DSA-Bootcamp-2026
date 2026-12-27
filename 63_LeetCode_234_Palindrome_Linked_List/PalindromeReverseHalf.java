/**
 * LeetCode 234 - Palindrome Linked List (Optimal: Find Middle + Reverse Second Half)
 *
 * Concept: A singly linked list cannot be walked backwards. So find the middle
 * with slow/fast pointers (slow starts at a dummy node before head), reverse
 * everything after slow, and compare the first half (from head) with the
 * reversed half (from prev) node by node. Stop when the reversed half ends.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac PalindromeReverseHalf.java
 *   java PalindromeReverseHalf
 */
public class PalindromeReverseHalf {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean isPalindrome(ListNode head) {
        // Step 1: find the middle
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: reverse the list after slow
        ListNode prev = null;
        ListNode current = slow.next;
        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // Step 3: compare head (front) with prev (acts as tail)
        while (prev != null) {
            if (head.val != prev.val) {
                return false;
            }
            prev = prev.next;
            head = head.next;
        }
        return true;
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

    public static void main(String[] args) {
        System.out.println(isPalindrome(buildList(new int[]{1, 2, 2, 1})));    // true
        System.out.println(isPalindrome(buildList(new int[]{1, 2})));          // false
        System.out.println(isPalindrome(buildList(new int[]{1, 2, 3, 2, 1}))); // true
        System.out.println(isPalindrome(buildList(new int[]{1, 2, 3, 4})));    // false
        System.out.println(isPalindrome(buildList(new int[]{1})));            // true
    }
}

