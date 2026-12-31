import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 111 - Minimum Depth of Binary Tree (combined demo)
 *
 * Concept: the minimum depth is the number of nodes on the shortest path from
 * the root down to a LEAF (a node with no children). A missing child must not
 * be treated as a path of length 0.
 *
 * Approaches shown: 1) recursive DFS (video solution),
 *                   2) iterative BFS by levels (bonus).
 *
 * Complexity: Approach 1 - Time O(n), Space O(h) (O(n) for a skewed tree)
 *             Approach 2 - Time O(n), Space O(w) where w is the widest level
 *
 * Run:
 *   javac MinimumDepth.java
 *   java MinimumDepth
 */
public class MinimumDepth {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---------- Approach 1: recursive DFS ----------
    static int minDepthRecursive(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        int leftDepth = Integer.MAX_VALUE;
        int rightDepth = Integer.MAX_VALUE;
        if (root.left != null) {
            leftDepth = minDepthRecursive(root.left);
        }
        if (root.right != null) {
            rightDepth = minDepthRecursive(root.right);
        }
        return Math.min(leftDepth, rightDepth) + 1;
    }

    // ---------- Approach 2: iterative BFS ----------
    static int minDepthBfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int depth = 1;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (node.left == null && node.right == null) {
                    return depth;
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            depth++;
        }
        return depth;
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
            {3, 9, 20, null, null, 15, 7}, {2, null, 3, null, 4, null, 5, null, 6}, {1}, {}, {1, 2}, {1, 2, 3}
        };
        for (Integer[] tree : trees) {
            int recursive = minDepthRecursive(buildTree(tree));
            int bfs = minDepthBfs(buildTree(tree));
            System.out.println(Arrays.toString(tree) + " -> " + recursive
                    + " (approaches agree: " + (recursive == bfs) + ")");
        }
        // Expected output:
        // [3, 9, 20, null, null, 15, 7] -> 2 (approaches agree: true)
        // [2, null, 3, null, 4, null, 5, null, 6] -> 5 (approaches agree: true)
        // [1] -> 1 (approaches agree: true)
        // [] -> 0 (approaches agree: true)
        // [1, 2] -> 2 (approaches agree: true)
        // [1, 2, 3] -> 2 (approaches agree: true)
    }
}

