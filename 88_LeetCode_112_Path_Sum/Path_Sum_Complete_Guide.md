# LeetCode 112 – Path Sum

**Video Link:** https://www.youtube.com/watch?v=ANR85j2_ir0
**Video Title:** LeetCode 112: Path Sum

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Recursion with a Helper](#approach-1-recursion-with-a-helper)
5. [Approach 2: Subtract from the Target (Bonus)](#approach-2-subtract-from-the-target-bonus)
6. [Approach 3: Iterative DFS with Stacks (Bonus)](#approach-3-iterative-dfs-with-stacks-bonus)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Path_Sum_Complete_Guide.md` – this guide
- `PathSum.java` – combined demo running all three approaches
- `PathSumRecursiveHelper.java` – standalone recursive solution with a helper
- `PathSumSubtractTarget.java` – standalone recursive solution without a helper
- `PathSumIterativeStack.java` – standalone iterative solution with stacks

```powershell
javac PathSumRecursiveHelper.java
java PathSumRecursiveHelper
```

---

## Introduction

Given a binary tree and a number, decide whether some **root-to-leaf path** has values that add up to that number. This is a classic **recursion on trees** problem: a big tree is split into the left and right subtrees, and the same question is asked of each.

---

## Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return `true` if the tree has a **root-to-leaf** path such that adding up all the values along the path equals `targetSum`. A **leaf** is a node with **no children**.

| Tree (level order) | `targetSum` | Result | Why |
|---|---|---|---|
| `[5,4,8,11,null,13,4,7,2,null,null,null,1]` | `22` | `true` | `5 → 4 → 11 → 2` |
| `[1,2,3]` | `5` | `false` | paths sum to `3` and `4` |
| `[]` | `0` | `false` | no tree, no path |
| `[5,4]` | `5` | `false` | `5` is not a leaf |

---

## Core Concepts

### Concept 1: The path must end at a leaf
The path must go from the root to a **leaf**. A node with one child is not a leaf, even if its own path sum matches. In the tree `5 → 4` with target `5`, the root `5` has the sum `5`, but it has a child, so the answer is `false`.

```mermaid
graph TD
    A["5 (not a leaf)"] --> B["4 (leaf)"]
    A --> C["null"]
```

A single node `5` with target `5` is both root and leaf, so the answer is `true`.

### Concept 2: Divide into smaller trees
Whatever the size of the tree, the question for a node reduces to the same question for its two children. If **either** side finds a valid path, the answer is `true`.

```mermaid
flowchart TD
    A["hasPath(node)"] --> B["hasPath(node.left)"]
    A --> C["hasPath(node.right)"]
    B --> D["answer = left OR right"]
    C --> D
```

### Concept 3: Carry the running sum
Each call needs three pieces of information:
- the current node,
- the sum of the values on the path above it (the **current sum**),
- the target, which never changes. The video keeps it in a field so the helper only needs the node and the sum.

### Concept 4: Compare only at a leaf
Checking `currentSum == target` is meaningful only when `node.left == null && node.right == null`. Checking in the middle of the tree would accept paths that do not end at a leaf.

### Concept 5: Base cases
- `node == null` → `false`. This covers an empty tree and a missing child.
- leaf → `currentSum == target`.

```mermaid
flowchart TD
    A["visit node"] --> B{"node is null?"}
    B -- Yes --> C["return false"]
    B -- No --> D["currentSum += node.val"]
    D --> E{"leaf?"}
    E -- Yes --> F["return currentSum == target"]
    E -- No --> G["return left OR right"]
```

---

## Approach 1: Recursion with a Helper

1. Store `targetSum` in a field `target`.
2. Call `helper(root, 0)`.
3. In `helper(node, currentSum)`:
   - If `node` is `null`, return `false`.
   - Add `node.val` to `currentSum`.
   - If `node` is a leaf, return `currentSum == target`.
   - Otherwise return `helper(node.left, currentSum) || helper(node.right, currentSum)`.

The helper is needed because the required function signature has no place for the running sum.

---

## Approach 2: Subtract from the Target (Bonus)

Instead of growing a sum, shrink the target: a path with sum `S` exists below a node exactly when a path with sum `S - node.val` exists below one of its children. No field and no helper are needed.

- `null` → `false`
- leaf → `targetSum == node.val`
- otherwise → `hasPathSum(left, targetSum - val) || hasPathSum(right, targetSum - val)`

---

## Approach 3: Iterative DFS with Stacks (Bonus)

Replace the recursion with two stacks: one for nodes still to visit and one for the sum of the path to each of them.

1. Push the root and `root.val`.
2. Pop a node and its sum.
3. If it is a leaf and the sum equals the target, return `true`.
4. Otherwise push its non-null children with `sum + child.val`.
5. If the stacks empty without success, return `false`.

---

## Worked Examples

### Example 1: `[5,4,8,11,null,13,4,7,2,null,null,null,1]`, target `22`

```mermaid
graph TD
    A["5"] --> B["4"]
    A --> C["8"]
    B --> D["11"]
    C --> E["13"]
    C --> F["4"]
    D --> G["7"]
    D --> H["2"]
    F --> I["1"]
```

All root-to-leaf paths:

| Path | Sum | Equals 22? |
|---|---|---|
| `5 → 4 → 11 → 7` | 27 | no |
| `5 → 4 → 11 → 2` | 22 | **yes** |
| `5 → 8 → 13` | 26 | no |
| `5 → 8 → 4 → 1` | 18 | no |

Result: `true` ✅

Recursive trace along the successful path (Approach 1):

```mermaid
sequenceDiagram
    participant R as node 5
    participant N4 as node 4
    participant N11 as node 11
    participant N2 as node 2
    R->>N4: helper(4, 5)
    N4->>N11: helper(11, 9)
    N11->>N2: helper(2, 20)
    Note over N2: sum 22, a leaf, equals target
    N2-->>N11: true
    N11-->>N4: true OR ...
    N4-->>R: true OR ...
```

### Example 2: `[1,2,3]`, target `5`
- Path `1 → 2` has sum `3`.
- Path `1 → 3` has sum `4`.

Neither equals `5` → `false` ✅

### Example 3: `[]`, target `0`
The root is `null` → `false` ✅ (an empty tree has no path, even for target `0`).

### Example 4: `[5,4]`, target `5`
- Root `5` has a left child, so it is not a leaf; the sum `5` is not checked there.
- Its right child is `null` → `false`.
- Leaf `4` has the path sum `9`, not `5`.

Result: `false` ✅

### Example 5: `[1]`, target `1`
The root is a leaf with sum `1` → `true` ✅

### Example 6: `[1,2]`, target `1`
The only leaf is `2`, with path sum `3` → `false` ✅

### Example 7: negative values, `[-2,null,-3]`, target `-5`
The only leaf is `-3`, with path sum `-5` → `true` ✅. Because values can be negative, a partial sum cannot be abandoned early just because it is already too large or too small.

---

## Code

### Approach 1 – Recursion with a helper

```java
private int target;

public boolean hasPathSum(TreeNode root, int targetSum) {
    target = targetSum;
    return helper(root, 0);
}

private boolean helper(TreeNode node, int currentSum) {
    if (node == null) {
        return false;
    }
    currentSum += node.val;
    if (node.left == null && node.right == null) {
        return currentSum == target;          // only a leaf may end a path
    }
    boolean leftAnswer = helper(node.left, currentSum);
    boolean rightAnswer = helper(node.right, currentSum);
    return leftAnswer || rightAnswer;
}
```

### Approach 2 – Subtract from the target

```java
public static boolean hasPathSum(TreeNode root, int targetSum) {
    if (root == null) {
        return false;
    }
    if (root.left == null && root.right == null) {
        return targetSum == root.val;
    }
    int remaining = targetSum - root.val;
    return hasPathSum(root.left, remaining) || hasPathSum(root.right, remaining);
}
```

### Approach 3 – Iterative DFS

```java
public static boolean hasPathSum(TreeNode root, int targetSum) {
    if (root == null) {
        return false;
    }
    Stack<TreeNode> nodes = new Stack<>();
    Stack<Integer> sums = new Stack<>();
    nodes.push(root);
    sums.push(root.val);
    while (!nodes.isEmpty()) {
        TreeNode node = nodes.pop();
        int sum = sums.pop();
        if (node.left == null && node.right == null && sum == targetSum) {
            return true;
        }
        if (node.right != null) {
            nodes.push(node.right);
            sums.push(sum + node.right.val);
        }
        if (node.left != null) {
            nodes.push(node.left);
            sums.push(sum + node.left.val);
        }
    }
    return false;
}
```

### Output of the demo

Trees are written in level order, with `null` for a missing child.

```text
[5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1] target=22 -> true (approaches agree: true)
[1, 2, 3] target=5 -> false (approaches agree: true)
[] target=0 -> false (approaches agree: true)
[5, 4] target=5 -> false (approaches agree: true)
[1] target=1 -> true (approaches agree: true)
[1, 2] target=1 -> false (approaches agree: true)
[-2, null, -3] target=-5 -> true (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Recursion with a helper | `O(n)` | `O(n)` |
| Subtract from the target | `O(n)` | `O(n)` |
| Iterative DFS | `O(n)` | `O(n)` |

- Every node is visited at most once, so the time is `O(n)`.
- The recursion stack is as deep as the tree is high: `O(h)`, which is `O(n)` in the worst case of a skewed tree and `O(log n)` for a balanced one. The iterative version keeps its own stacks, which can also grow to `O(n)`.

---

## Tips & Tricks

- Tree problems: solve the question for one node assuming the children are already solved.
- When extra information is needed (a running sum), add a **helper** method or a parameter.
- Values that never change (`target`) can be fields; values that change per node must be parameters.
- Subtracting from the target is a neat way to avoid an extra parameter.
- Only check the sum at a leaf: `node.left == null && node.right == null`.
- Return `||` of the two subtrees: one valid path is enough.
- Recursion comes with practice. Do a dry run on a small tree to build confidence.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 113 – Path Sum II | collect all valid paths (backtracking) |
| LeetCode 437 – Path Sum III | paths need not start at the root or end at a leaf |
| LeetCode 129 – Sum Root to Leaf Numbers | carry a number down the path |
| LeetCode 257 – Binary Tree Paths | build every root-to-leaf path |
| LeetCode 104 – Maximum Depth of Binary Tree | basic recursion on a tree |
| LeetCode 111 – Minimum Depth of Binary Tree | leaf definition matters again |

---

## Common Mistakes to Avoid

- **Checking the sum at any node** – the path must end at a leaf, so `[5,4]` with target `5` is `false`.
- **Treating `null` as a leaf** – a `null` child means "no path here" and must return `false`; otherwise a node with one child would wrongly look like a leaf.
- **Returning `true` for an empty tree with target `0`** – an empty tree has no root-to-leaf path.
- **Using `&&` instead of `||`** – only one valid path is needed.
- **Pruning when the sum exceeds the target** – values can be negative, so a partial sum can still come back to the target.
- **Forgetting that the target stays constant** – pass it down unchanged (or keep it in a field), do not recompute it.

---

## Summary

- A valid path goes from the root to a **leaf** and its values add up to the target.
- Recursion: at each node add its value, at a leaf compare with the target, otherwise answer `left || right`.
- A helper (or subtracting from the target) carries the running sum.
- An iterative version with a node stack and a sum stack gives the same result.
- Time `O(n)`, space `O(n)` worst case (`O(h)` for the recursion stack).

