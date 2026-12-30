import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * LeetCode 112 - Path Sum
 * Approach 3 (bonus): iterative DFS with explicit stacks.
 *
 * Idea: one stack holds the nodes still to visit, a parallel stack holds the
 * sum of the path from the root to that node (inclusive). Pop a node, and if
 * it is a leaf compare its path sum with the target; otherwise push the
 * children with their extended sums.
 *
 * Complexity: Time O(n), Space O(n) worst case
 *
 * Run:
 *   javac PathSumIterativeStack.java
 *   java PathSumIterativeStack
 */
public class PathSumIterativeStack {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        Stack<TreeNode> nodes = new Stack<>();
        Stack<Integer> sums = new Stack<>();
        nodes.push(root);
        sums.push(root.val);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int sum = sums.pop();
            if (node.left == null && node.right == null && sum == targetSum) {
                return true;
            }
            if (node.right != null) {
                nodes.push(node.right);
                sums.push(sum + node.right.val);
            }
            if (node.left != null) {
                nodes.push(node.left);
                sums.push(sum + node.left.val);
            }
        }
        return false;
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
                    + hasPathSum(buildTree(trees[i]), targets[i]));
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

