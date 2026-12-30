import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * LeetCode 112 - Path Sum
 * Combined demo: runs all three approaches on every test case and checks
 * that they agree.
 *
 * Approaches:
 *   1. Recursion with a helper and running sum   - Time O(n), Space O(h)
 *   2. Recursion subtracting from the target     - Time O(n), Space O(h)
 *   3. Iterative DFS with explicit stacks        - Time O(n), Space O(n)
 *
 * Run:
 *   javac PathSum.java
 *   java PathSum
 */
public class PathSum {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---- Approach 1 ----
    static class RecursiveHelper {
        private int target;

        boolean hasPathSum(TreeNode root, int targetSum) {
            target = targetSum;
            return helper(root, 0);
        }

        private boolean helper(TreeNode node, int currentSum) {
            if (node == null) {
                return false;
            }
            currentSum += node.val;
            if (node.left == null && node.right == null) {
                return currentSum == target;
            }
            boolean leftAnswer = helper(node.left, currentSum);
            boolean rightAnswer = helper(node.right, currentSum);
            return leftAnswer || rightAnswer;
        }
    }

    // ---- Approach 2 ----
    static boolean subtractTarget(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }
        int remaining = targetSum - root.val;
        return subtractTarget(root.left, remaining) || subtractTarget(root.right, remaining);
    }

    // ---- Approach 3 ----
    static boolean iterativeStack(TreeNode root, int targetSum) {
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
            TreeNode root = buildTree(trees[i]);
            boolean first = new RecursiveHelper().hasPathSum(root, targets[i]);
            boolean second = subtractTarget(root, targets[i]);
            boolean third = iterativeStack(root, targets[i]);
            System.out.println(Arrays.toString(trees[i]) + " target=" + targets[i] + " -> " + first
                    + " (approaches agree: " + (first == second && second == third) + ")");
        }
        // Expected output:
        // [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1] target=22 -> true (approaches agree: true)
        // [1, 2, 3] target=5 -> false (approaches agree: true)
        // [] target=0 -> false (approaches agree: true)
        // [5, 4] target=5 -> false (approaches agree: true)
        // [1] target=1 -> true (approaches agree: true)
        // [1, 2] target=1 -> false (approaches agree: true)
        // [-2, null, -3] target=-5 -> true (approaches agree: true)
    }
}

