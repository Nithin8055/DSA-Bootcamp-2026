import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 236 - Lowest Common Ancestor of a Binary Tree (standalone: recursive DFS)
 *
 * Concept: for a node, ask the left and right subtrees whether they contain p or q.
 *  - null node          -> null
 *  - node is p or q     -> return node
 *  - only one side finds something -> pass that answer up
 *  - both sides find something     -> this node is the LCA
 *
 * Complexity: Time O(n), Space O(h) (O(n) for a skewed tree).
 *
 * Run:
 *   javac LowestCommonAncestorRecursive.java
 *   java LowestCommonAncestorRecursive
 */
public class LowestCommonAncestorRecursive {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        if (root == p || root == q) {
            return root;
        }
        TreeNode leftAnswer = lowestCommonAncestor(root.left, p, q);
        TreeNode rightAnswer = lowestCommonAncestor(root.right, p, q);
        if (leftAnswer == null) {
            return rightAnswer;
        }
        if (rightAnswer == null) {
            return leftAnswer;
        }
        return root;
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

    /** Finds the node holding the given value (values are unique). */
    static TreeNode find(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root;
        }
        TreeNode inLeft = find(root.left, val);
        return inLeft != null ? inLeft : find(root.right, val);
    }

    public static void main(String[] args) {
        Integer[] big = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};
        int[][] pairs = {{5, 1}, {5, 4}, {6, 4}, {6, 8}, {7, 4}, {3, 8}};
        TreeNode root = buildTree(big);
        for (int[] pair : pairs) {
            TreeNode answer = lowestCommonAncestor(root, find(root, pair[0]), find(root, pair[1]));
            System.out.println("p=" + pair[0] + ", q=" + pair[1] + " -> " + answer.val);
        }
        TreeNode small = buildTree(new Integer[] {1, 2});
        TreeNode answer = lowestCommonAncestor(small, find(small, 1), find(small, 2));
        System.out.println("tree [1, 2], p=1, q=2 -> " + answer.val);
        // Expected output:
        // p=5, q=1 -> 3
        // p=5, q=4 -> 5
        // p=6, q=4 -> 5
        // p=6, q=8 -> 3
        // p=7, q=4 -> 2
        // p=3, q=8 -> 3
        // tree [1, 2], p=1, q=2 -> 1
    }
}

