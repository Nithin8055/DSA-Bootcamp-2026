import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 141 - Linked List Cycle
 *
 * Given the head of a linked list, determine if it has a cycle.
 *
 * This file contains both approaches discussed in the guide:
 *  1. HashSet of visited nodes (O(n) time, O(n) space)
 *  2. Floyd's Tortoise and Hare - slow/fast pointers (O(n) time, O(1) space)
 *
 * Run:
 *   javac LinkedListCycle.java
 *   java LinkedListCycle
 */
public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean hasCycleHashSet(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode curr = head;
        while (curr != null) {
            if (visited.contains(curr)) {
                return true;
            }
            visited.add(curr);
            curr = curr.next;
        }
        return false;
    }

    public static boolean hasCycleFloyd(ListNode head) {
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

    /** Builds 1 -> 2 -> ... -> (back to node at cycleIndex, or null if < 0). */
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
        int[][] valuesList = {{1, 2, 3, 4, 5}, {1, 2, 3, 4, 5}, {1}, {1, 2}};
        int[] cycleIndices = {1, -1, 0, -1};

        for (int i = 0; i < valuesList.length; i++) {
            ListNode headForSet = buildList(valuesList[i], cycleIndices[i]);
            ListNode headForFloyd = buildList(valuesList[i], cycleIndices[i]);

            boolean viaHashSet = hasCycleHashSet(headForSet);
            boolean viaFloyd = hasCycleFloyd(headForFloyd);
            assert viaHashSet == viaFloyd : "Mismatch between approaches!";
            System.out.println(viaHashSet);
        }
    }
}

