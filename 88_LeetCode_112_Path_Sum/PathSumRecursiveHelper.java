import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 112 - Path Sum
 * Approach 1: recursion with a helper that carries the running sum
 * (the approach from the video).
 *
 * Idea: the target stays the same for the whole tree, so it is stored in a
 * field; the helper carries the current node and the sum of the values above
 * it. The sum is compared with the target ONLY at a leaf (no children).
 * Otherwise the answer is "left subtree works OR right subtree works".
 *
 * Complexity: Time O(n), Space O(h) recursion stack, O(n) worst case
 *
 * Run:
 *   javac PathSumRecursiveHelper.java
 *   java PathSumRecursiveHelper
 */
public class PathSumRecursiveHelper {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private int target;

    public boolean hasPathSum(TreeNode root, int targetSum) {
        target = targetSum;
        return helper(root, 0);
    }

    private boolean helper(TreeNode node, int currentSum) {
        if (node == null) {
            return false;
        }
        currentSum += node.val;
        if (node.left == null && node.right == null) {
            return currentSum == target;          // only a leaf may end a path
        }
        boolean leftAnswer = helper(node.left, currentSum);
        boolean rightAnswer = helper(node.right, currentSum);
        return leftAnswer || rightAnswer;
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
                {5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1},
                {1, 2, 3},
                {},
                {5, 4},
                {1},
                {1, 2},
                {-2, null, -3}
        };
        int[] targets = {22, 5, 0, 5, 1, 1, -5};
        for (int i = 0; i < trees.length; i++) {
            System.out.println(Arrays.toString(trees[i]) + " target=" + targets[i] + " -> "
                    + new PathSumRecursiveHelper().hasPathSum(buildTree(trees[i]), targets[i]));
        }
        // Expected output:
        // [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1] target=22 -> true
        // [1, 2, 3] target=5 -> false
        // [] target=0 -> false
        // [5, 4] target=5 -> false
        // [1] target=1 -> true
        // [1, 2] target=1 -> false
        // [-2, null, -3] target=-5 -> true
    }
}

