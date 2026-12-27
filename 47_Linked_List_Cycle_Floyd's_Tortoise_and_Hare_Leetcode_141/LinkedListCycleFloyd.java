/**
 * LeetCode 141 - Linked List Cycle (Floyd's Tortoise and Hare)
 *
 * Concept: Use a slow pointer (1 step at a time) and a fast pointer (2 steps
 * at a time), both starting at head. The gap between them shrinks by exactly
 * 1 node every iteration once inside a cycle, so they are guaranteed to meet
 * if a cycle exists. If fast (or fast.next) reaches null first, there is no
 * cycle.
 *
 * Complexity: Time O(n), Space O(1).
 *
 * Run:
 *   javac LinkedListCycleFloyd.java
 *   java LinkedListCycleFloyd
 */
public class LinkedListCycleFloyd {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    /** Builds 1 -> 2 -> 3 -> 4 -> 5 -> (back to node at cycleIndex, or null if < 0). */
    private static ListNode buildList(int[] values, int cycleIndex) {
        ListNode head = new ListNode(values[0]);
        ListNode curr = head;
        ListNode cycleNode = (cycleIndex == 0) ? head : null;
        for (int i = 1; i < values.length; i++) {
            curr.next = new ListNode(values[i]);
            curr = curr.next;
            if (i == cycleIndex) {
                cycleNode = curr;
            }
        }
        if (cycleIndex >= 0) {
            curr.next = cycleNode;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(hasCycle(buildList(new int[]{1, 2, 3, 4, 5}, 1)));  // true (cycle to node '2')
        System.out.println(hasCycle(buildList(new int[]{1, 2, 3, 4, 5}, -1))); // false (null-terminated)
        System.out.println(hasCycle(buildList(new int[]{1}, 0)));              // true (single node points to itself)
        System.out.println(hasCycle(buildList(new int[]{1, 2}, -1)));          // false
    }
}

