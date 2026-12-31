import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 543 - Diameter of Binary Tree (combined demo)
 *
 * Concept: the diameter is the number of edges on the longest path between any
 * two nodes. For every node, the longest path passing through it is
 * (longest path down the left) + (longest path down the right).
 *
 * Approaches shown: 1) one pass with a running maximum (video solution),
 *                   2) brute force that recomputes the depth for every node.
 *
 * Complexity: Approach 1 - Time O(n), Space O(h) (O(n) for a skewed tree)
 *             Approach 2 - Time O(n^2) worst case, Space O(h)
 *
 * Run:
 *   javac DiameterOfBinaryTree.java
 *   java DiameterOfBinaryTree
 */
public class DiameterOfBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---------- Approach 1: single pass, running maximum ----------
    static class OnePass {
        private int diameter = 0;

        int diameterOfBinaryTree(TreeNode root) {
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
    }

    // ---------- Approach 2: brute force ----------
    static int diameterBruteForce(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int throughRoot = depth(root.left) + depth(root.right);
        int inLeft = diameterBruteForce(root.left);
        int inRight = diameterBruteForce(root.right);
        return Math.max(throughRoot, Math.max(inLeft, inRight));
    }

    static int depth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(depth(root.left), depth(root.right)) + 1;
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
            int onePass = new OnePass().diameterOfBinaryTree(buildTree(tree));
            int brute = diameterBruteForce(buildTree(tree));
            System.out.println(Arrays.toString(tree) + " -> " + onePass
                    + " (approaches agree: " + (onePass == brute) + ")");
        }
        // Expected output:
        // [1, 2, 3, 4, 5] -> 3 (approaches agree: true)
        // [1, 2] -> 1 (approaches agree: true)
        // [1] -> 0 (approaches agree: true)
        // [] -> 0 (approaches agree: true)
        // [1, 2, null, 3, 4, 5, null, null, 6] -> 4 (approaches agree: true)
        // [1, null, 2, null, 3] -> 2 (approaches agree: true)
    }
}

