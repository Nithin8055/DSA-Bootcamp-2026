import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
/**
 * LeetCode 1448 - Count Good Nodes in Binary Tree (Approach 2: Iterative DFS (Bonus))
 *
 * Concept: same idea as the recursion, but an explicit stack stores each node together with the path maximum.
 *
 * Complexity: Time O(n), Space O(h) for a balanced tree (O(n) worst case).
 *
 * Run:
 *   javac GoodNodesIterativeStack.java
 *   java GoodNodesIterativeStack
 */
public class GoodNodesIterativeStack {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) {
            this.val = val;
        }
    }
    static int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int count = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> maxes = new ArrayDeque<>();
        nodes.push(root);
        maxes.push(Integer.MIN_VALUE);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int currentMax = maxes.pop();
            if (node.val >= currentMax) {
                count++;
                currentMax = node.val;
            }
            if (node.right != null) {
                nodes.push(node.right);
                maxes.push(currentMax);
            }
            if (node.left != null) {
                nodes.push(node.left);
                maxes.push(currentMax);
            }
        }
        return count;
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
