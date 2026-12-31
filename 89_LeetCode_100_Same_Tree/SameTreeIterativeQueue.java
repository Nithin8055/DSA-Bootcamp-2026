import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 100 - Same Tree (Approach 3: Iterative BFS with a queue of pairs)
 *
 * Concept: walk both trees level by level. Poll two nodes at a time, compare
 * them, and enqueue their left children and right children in the same order.
 *
 * Complexity: Time O(n), Space O(w) where w is the maximum width of the tree
 *             (O(n) in the worst case).
 *
 * Run:
 *   javac SameTreeIterativeQueue.java
 *   java SameTreeIterativeQueue
 */
public class SameTreeIterativeQueue {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static boolean isSameTree(TreeNode a, TreeNode b) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(a);
        queue.add(b);
        while (!queue.isEmpty()) {
            TreeNode first = queue.poll();
            TreeNode second = queue.poll();
            if (first == null && second == null) {
                continue;
            }
            if (first == null || second == null || first.val != second.val) {
                return false;
            }
            queue.add(first.left);
            queue.add(second.left);
            queue.add(first.right);
            queue.add(second.right);
        }
        return true;
    }

    /** Builds a tree from a level-order array where null means "no node". */
    static TreeNode buildTree(Integer[] values) {
        if (values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();
            if (i < values.length && values[i] != null) {
                node.left = new TreeNode(values[i]);
                queue.add(node.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                node.right = new TreeNode(values[i]);
                queue.add(node.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        Integer[][] first = {{1, 2, 3}, {1, 2}, {1, 2, 1}, {}, {}, {1}, {1, 2, 3}};
        Integer[][] second = {{1, 2, 3}, {1, null, 2}, {1, 1, 2}, {}, {1}, {1}, {1, 2, 4}};
        for (int i = 0; i < first.length; i++) {
            boolean result = isSameTree(buildTree(first[i]), buildTree(second[i]));
            System.out.println(Arrays.toString(first[i]) + " vs " + Arrays.toString(second[i]) + " -> " + result);
        }
        // Expected output:
        // [1, 2, 3] vs [1, 2, 3] -> true
        // [1, 2] vs [1, null, 2] -> false
        // [1, 2, 1] vs [1, 1, 2] -> false
        // [] vs [] -> true
        // [] vs [1] -> false
        // [1] vs [1] -> true
        // [1, 2, 3] vs [1, 2, 4] -> false
    }
}

