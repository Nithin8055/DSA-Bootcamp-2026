import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 1448 - Count Good Nodes in Binary Tree (combined demo)
 *
 * Concept: a node is "good" when no node on the path from the root to it has a
 * larger value. Carry the maximum seen so far down the tree and compare each
 * node against it.
 *
 * Approaches shown: 1) recursive DFS, 2) iterative DFS with a stack.
 *
 * Complexity: Time O(n), Space O(h) for the recursion stack
 *             (O(n) for a skewed tree, O(log n) for a balanced one).
 *
 * Run:
 *   javac GoodNodes.java
 *   java GoodNodes
 */
public class GoodNodes {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---------- Approach 1: recursive DFS ----------
    static int goodNodesRecursive(TreeNode root) {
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

    // ---------- Approach 2: iterative DFS ----------
    static int goodNodesIterative(TreeNode root) {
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
            int recursive = goodNodesRecursive(buildTree(tree));
            int iterative = goodNodesIterative(buildTree(tree));
            System.out.println(Arrays.toString(tree) + " -> " + recursive
                    + " (approaches agree: " + (recursive == iterative) + ")");
        }
        // Expected output:
        // [3, 1, 4, 3, null, 1, 5] -> 4 (approaches agree: true)
        // [3, 3, null, 4, 2] -> 3 (approaches agree: true)
        // [1] -> 1 (approaches agree: true)
        // [] -> 0 (approaches agree: true)
        // [5, 4, 6, null, null, 3, 7] -> 3 (approaches agree: true)
        // [9, null, 3, 6] -> 1 (approaches agree: true)
    }
}

