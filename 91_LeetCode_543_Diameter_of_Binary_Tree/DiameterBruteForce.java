import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 543 - Diameter of Binary Tree (standalone: brute force, bonus)
 *
 * Concept: for every node compute depth(left) + depth(right), then take the
 * best of "through this node", "inside the left subtree" and "inside the right
 * subtree". Depth is recomputed again and again, which makes it slower.
 *
 * Complexity: Time O(n^2) worst case (skewed tree), Space O(h).
 *
 * Run:
 *   javac DiameterBruteForce.java
 *   java DiameterBruteForce
 */
public class DiameterBruteForce {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int throughRoot = depth(root.left) + depth(root.right);
        int inLeft = diameterOfBinaryTree(root.left);
        int inRight = diameterOfBinaryTree(root.right);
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
            System.out.println(Arrays.toString(tree) + " -> " + diameterOfBinaryTree(buildTree(tree)));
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

