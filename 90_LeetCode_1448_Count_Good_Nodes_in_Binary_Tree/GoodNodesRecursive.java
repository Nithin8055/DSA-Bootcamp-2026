import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
/**
 * LeetCode 1448 - Count Good Nodes in Binary Tree (Approach 1: Recursive DFS)
 *
 * Concept: carry the maximum value seen on the path from the root; a node is good when its value is >= that maximum.
 *
 * Complexity: Time O(n), Space O(h) for the recursion stack (O(n) for a skewed tree, O(log n) for a balanced one).
 *
 * Run:
 *   javac GoodNodesRecursive.java
 *   java GoodNodesRecursive
 */
public class GoodNodesRecursive {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) {
            this.val = val;
        }
    }
    static int goodNodes(TreeNode root) {
        return helper(root, Integer.MIN_VALUE);
    }
    /** Counts good nodes in this subtree; currentMax is the largest value on the path from the root. */
    static int helper(TreeNode root, int currentMax) {
        if (root == null) {
            return 0;
        }
        int rootAnswer = 0;
        if (root.val >= currentMax) {
            rootAnswer = 1;
            currentMax = root.val;
        }
        int leftAnswer = helper(root.left, currentMax);
        int rightAnswer = helper(root.right, currentMax);
        return leftAnswer + rightAnswer + rootAnswer;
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
            {3, 1, 4, 3, null, 1, 5}, {3, 3, null, 4, 2}, {1}, {}, {5, 4, 6, null, null, 3, 7}, {9, null, 3, 6}
        };
        for (Integer[] tree : trees) {
            System.out.println(Arrays.toString(tree) + " -> " + goodNodes(buildTree(tree)));
        }
        // Expected output:
        // [3, 1, 4, 3, null, 1, 5] -> 4
        // [3, 3, null, 4, 2] -> 3
        // [1] -> 1
        // [] -> 0
        // [5, 4, 6, null, null, 3, 7] -> 3
        // [9, null, 3, 6] -> 1
    }
}
