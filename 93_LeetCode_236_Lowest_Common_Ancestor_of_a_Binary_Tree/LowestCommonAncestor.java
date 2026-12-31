import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 236 - Lowest Common Ancestor of a Binary Tree (combined demo)
 *
 * Concept: the lowest common ancestor (LCA) of p and q is the deepest node that
 * has both p and q in its subtree. A node counts as its own descendant.
 *
 * Approaches shown: 1) recursive DFS (video solution),
 *                   2) parent map + ancestor set (bonus).
 *
 * Complexity: Approach 1 - Time O(n), Space O(h) (O(n) for a skewed tree)
 *             Approach 2 - Time O(n), Space O(n)
 *
 * Run:
 *   javac LowestCommonAncestor.java
 *   java LowestCommonAncestor
 */
public class LowestCommonAncestor {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---------- Approach 1: recursive DFS ----------
    static TreeNode lcaRecursive(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        if (root == p || root == q) {
            return root;
        }
        TreeNode leftAnswer = lcaRecursive(root.left, p, q);
        TreeNode rightAnswer = lcaRecursive(root.right, p, q);
        if (leftAnswer == null) {
            return rightAnswer;
        }
        if (rightAnswer == null) {
            return leftAnswer;
        }
        return root;
    }

    // ---------- Approach 2: parent map ----------
    static TreeNode lcaParentMap(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        parent.put(root, null);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!parent.containsKey(p) || !parent.containsKey(q)) {
            TreeNode node = stack.pop();
            if (node.left != null) {
                parent.put(node.left, node);
                stack.push(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                stack.push(node.right);
            }
        }
        Set<TreeNode> ancestorsOfP = new HashSet<>();
        for (TreeNode node = p; node != null; node = parent.get(node)) {
            ancestorsOfP.add(node);
        }
        TreeNode node = q;
        while (!ancestorsOfP.contains(node)) {
            node = parent.get(node);
        }
        return node;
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
            TreeNode p = find(root, pair[0]);
            TreeNode q = find(root, pair[1]);
            int recursive = lcaRecursive(root, p, q).val;
            int parentMap = lcaParentMap(root, p, q).val;
            System.out.println("p=" + pair[0] + ", q=" + pair[1] + " -> " + recursive
                    + " (approaches agree: " + (recursive == parentMap) + ")");
        }
        TreeNode small = buildTree(new Integer[] {1, 2});
        int recursive = lcaRecursive(small, find(small, 1), find(small, 2)).val;
        int parentMap = lcaParentMap(small, find(small, 1), find(small, 2)).val;
        System.out.println("tree [1, 2], p=1, q=2 -> " + recursive
                + " (approaches agree: " + (recursive == parentMap) + ")");
        // Expected output:
        // p=5, q=1 -> 3 (approaches agree: true)
        // p=5, q=4 -> 5 (approaches agree: true)
        // p=6, q=4 -> 5 (approaches agree: true)
        // p=6, q=8 -> 3 (approaches agree: true)
        // p=7, q=4 -> 2 (approaches agree: true)
        // p=3, q=8 -> 3 (approaches agree: true)
        // tree [1, 2], p=1, q=2 -> 1 (approaches agree: true)
    }
}

