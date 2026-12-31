import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * LeetCode 100 - Same Tree (Approach 2: Iterative DFS with a stack of pairs)
 *
 * Concept: keep pairs of nodes that must match. Pop a pair, compare it, then
 * push the matching left pair and right pair. Any mismatch returns false.
 *
 * Complexity: Time O(n), Space O(n) in the worst case for the stack.
 *
 * Run:
 *   javac SameTreeIterativeStack.java
 *   java SameTreeIterativeStack
 */
public class SameTreeIterativeStack {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static boolean isSameTree(TreeNode a, TreeNode b) {
        Stack<TreeNode> stack = new Stack<>();
        stack.push(a);
        stack.push(b);
        while (!stack.isEmpty()) {
            TreeNode second = stack.pop();
            TreeNode first = stack.pop();
            if (first == null && second == null) {
                continue;
            }
            if (first == null || second == null || first.val != second.val) {
                return false;
            }
            stack.push(first.right);
            stack.push(second.right);
            stack.push(first.left);
            stack.push(second.left);
        }
        return true;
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
        Integer[][] first = {{1, 2, 3}, {1, 2}, {1, 2, 1}, {}, {}, {1}, {1, 2, 3}};
        Integer[][] second = {{1, 2, 3}, {1, null, 2}, {1, 1, 2}, {}, {1}, {1}, {1, 2, 4}};
        for (int i = 0; i < first.length; i++) {
            boolean result = isSameTree(buildTree(first[i]), buildTree(second[i]));
            System.out.println(Arrays.toString(first[i]) + " vs " + Arrays.toString(second[i]) + " -> " + result);
        }
        // Expected output:
        // [1, 2, 3] vs [1, 2, 3] -> true
        // [1, 2] vs [1, null, 2] -> false
        // [1, 2, 1] vs [1, 1, 2] -> false
        // [] vs [] -> true
        // [] vs [1] -> false
        // [1] vs [1] -> true
        // [1, 2, 3] vs [1, 2, 4] -> false
    }
}

