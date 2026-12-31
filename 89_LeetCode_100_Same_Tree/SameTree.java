import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * LeetCode 100 - Same Tree
 * Combined demo: runs all three approaches on every test case and checks
 * that they agree.
 *
 * Approaches:
 *   1. Recursion                    - Time O(n), Space O(h)
 *   2. Iterative DFS (stack)        - Time O(n), Space O(n)
 *   3. Iterative BFS (queue)        - Time O(n), Space O(n)
 *
 * Run:
 *   javac SameTree.java
 *   java SameTree
 */
public class SameTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // ---- Approach 1 ----
    static boolean recursive(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.val != b.val) {
            return false;
        }
        boolean leftAnswer = recursive(a.left, b.left);
        boolean rightAnswer = recursive(a.right, b.right);
        return leftAnswer && rightAnswer;
    }

    // ---- Approach 2 ----
    static boolean iterativeStack(TreeNode a, TreeNode b) {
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

    // ---- Approach 3 ----
    static boolean iterativeQueue(TreeNode a, TreeNode b) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(a);
        queue.add(b);
        while (!queue.isEmpty()) {
            TreeNode first = queue.poll();
            TreeNode second = queue.poll();
            if (first == null && second == null) {
                continue;
            }
            if (first == null || second == null || first.val != second.val) {
                return false;
            }
            queue.add(first.left);
            queue.add(second.left);
            queue.add(first.right);
            queue.add(second.right);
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
            TreeNode a = buildTree(first[i]);
            TreeNode b = buildTree(second[i]);
            boolean one = recursive(a, b);
            boolean two = iterativeStack(a, b);
            boolean three = iterativeQueue(a, b);
            System.out.println(Arrays.toString(first[i]) + " vs " + Arrays.toString(second[i]) + " -> " + one
                    + " (approaches agree: " + (one == two && two == three) + ")");
        }
        // Expected output:
        // [1, 2, 3] vs [1, 2, 3] -> true (approaches agree: true)
        // [1, 2] vs [1, null, 2] -> false (approaches agree: true)
        // [1, 2, 1] vs [1, 1, 2] -> false (approaches agree: true)
        // [] vs [] -> true (approaches agree: true)
        // [] vs [1] -> false (approaches agree: true)
        // [1] vs [1] -> true (approaches agree: true)
        // [1, 2, 3] vs [1, 2, 4] -> false (approaches agree: true)
    }
}

