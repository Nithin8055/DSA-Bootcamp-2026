/**
 * LeetCode 234 - Palindrome Linked List (Recursive Approach)
 *
 * Concept: Recurse to the end of the list; the call stack then hands back
 * nodes from the tail towards the head. A field `left` starts at head and
 * moves forward after each successful comparison, so each returning node
 * (acting as the tail pointer) is compared with `left`.
 *
 * Complexity: Time O(n), Space O(n) due to the recursion stack.
 * (Not optimal, but a common follow-up when the interviewer asks for recursion.)
 *
 * Run:
 *   javac PalindromeRecursive.java
 *   java PalindromeRecursive
 */
public class PalindromeRecursive {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Front pointer shared by both methods
    private static ListNode left;

    public static boolean isPalindrome(ListNode head) {
        left = head;
        return helper(head);
    }

    private static boolean helper(ListNode node) {
        if (node == null) {
            return true; // empty list is a palindrome
        }

        boolean smallAnswer = helper(node.next);
        if (!smallAnswer) {
            return false; // already found a mismatch
        }

        if (left.val != node.val) {
            return false;
        }
        left = left.next; // node moves back by itself as the stack unwinds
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

