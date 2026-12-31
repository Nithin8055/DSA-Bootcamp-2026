import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 111 - Minimum Depth of Binary Tree (standalone: iterative BFS, bonus)
 *
 * Concept: walk the tree level by level. The first leaf found is on the
 * shallowest level, so its level number is the minimum depth.
 *
 * Complexity: Time O(n), Space O(w) where w is the widest level.
 *
 * Run:
 *   javac MinimumDepthBfs.java
 *   java MinimumDepthBfs
 */
public class MinimumDepthBfs {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int minDepth(TreeNode root) {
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
            System.out.println(Arrays.toString(tree) + " -> " + minDepth(buildTree(tree)));
        }
        // Expected output:
        // [3, 9, 20, null, null, 15, 7] -> 2
        // [2, null, 3, null, 4, null, 5, null, 6] -> 5
        // [1] -> 1
        // [] -> 0
        // [1, 2] -> 2
        // [1, 2, 3] -> 2
    }
}

