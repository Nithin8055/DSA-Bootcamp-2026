import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 543 - Diameter of Binary Tree (standalone: single-pass solution)
 *
 * Concept: a helper returns the longest downward path from a node, and at every
 * node we update a running maximum with leftPath + rightPath.
 *
 * Complexity: Time O(n), Space O(h) (O(n) for a skewed tree).
 *
 * Run:
 *   javac DiameterOnePass.java
 *   java DiameterOnePass
 */
public class DiameterOnePass {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        longestPath(root);
        return diameter;
    }

    /** Returns the longest downward path (in nodes) starting at this node. */
    private int longestPath(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftPath = longestPath(root.left);
        int rightPath = longestPath(root.right);
        diameter = Math.max(diameter, leftPath + rightPath);
        return Math.max(leftPath, rightPath) + 1;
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
        Integer[][] trees = {
            {1, 2, 3, 4, 5}, {1, 2}, {1}, {}, {1, 2, null, 3, 4, 5, null, null, 6}, {1, null, 2, null, 3}
        };
        for (Integer[] tree : trees) {
            int result = new DiameterOnePass().diameterOfBinaryTree(buildTree(tree));
            System.out.println(Arrays.toString(tree) + " -> " + result);
        }
        // Expected output:
        // [1, 2, 3, 4, 5] -> 3
        // [1, 2] -> 1
        // [1] -> 0
        // [] -> 0
        // [1, 2, null, 3, 4, 5, null, null, 6] -> 4
        // [1, null, 2, null, 3] -> 2
    }
}

