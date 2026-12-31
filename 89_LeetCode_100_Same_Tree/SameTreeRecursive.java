import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 100 - Same Tree (Approach 1: Recursion)
 *
 * Concept: two trees are the same when their roots match and their left
 * subtrees are the same and their right subtrees are the same.
 *
 * Complexity: Time O(n), Space O(h) for the recursion stack
 *             (O(n) for a skewed tree, O(log n) for a balanced one).
 *
 * Run:
 *   javac SameTreeRecursive.java
 *   java SameTreeRecursive
 */
public class SameTreeRecursive {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;                 // both empty
        }
        if (a == null || b == null) {
            return false;                // only one is empty
        }
        if (a.val != b.val) {
            return false;                // roots differ
        }
        boolean leftAnswer = isSameTree(a.left, b.left);
        boolean rightAnswer = isSameTree(a.right, b.right);
        return leftAnswer && rightAnswer;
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

