import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 141 - Linked List Cycle (HashSet Approach)
 *
 * Concept: Walk the list while remembering every visited node in a HashSet.
 * If we ever land on a node already present in the set, a cycle exists.
 *
 * Complexity: Time O(n), Space O(n) (stores a reference to every node).
 *
 * Run:
 *   javac LinkedListCycleHashSet.java
 *   java LinkedListCycleHashSet
 */
public class LinkedListCycleHashSet {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public static boolean hasCycle(ListNode head) {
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

