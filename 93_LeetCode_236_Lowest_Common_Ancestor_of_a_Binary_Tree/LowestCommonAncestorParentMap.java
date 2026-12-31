import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 236 - Lowest Common Ancestor of a Binary Tree (standalone: parent map, bonus)
 *
 * Concept: record the parent of every node, collect all ancestors of p
 * (including p itself), then climb from q until an ancestor of p is reached.
 *
 * Complexity: Time O(n), Space O(n).
 *
 * Run:
 *   javac LowestCommonAncestorParentMap.java
 *   java LowestCommonAncestorParentMap
 */
public class LowestCommonAncestorParentMap {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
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

