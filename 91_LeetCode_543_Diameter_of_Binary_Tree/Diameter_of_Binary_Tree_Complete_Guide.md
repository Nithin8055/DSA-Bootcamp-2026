# LeetCode 543 – Diameter of Binary Tree

**Video Link:** https://www.youtube.com/watch?v=FkxA9v5wmJM
**Video Title:** LeetCode 543: Diameter of Binary Tree

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Single Pass with a Running Maximum](#approach-1-single-pass-with-a-running-maximum)
5. [Approach 2: Brute Force (Bonus)](#approach-2-brute-force-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Diameter_of_Binary_Tree_Complete_Guide.md` – this guide
- `DiameterOfBinaryTree.java` – combined demo running both approaches
- `DiameterOnePass.java` – standalone single-pass solution
- `DiameterBruteForce.java` – standalone brute-force solution

```powershell
javac DiameterOnePass.java
java DiameterOnePass
```

---

## Introduction

The diameter of a binary tree is the length of the longest path between any two nodes. The path does not have to pass through the root. The key idea: for every node, the longest path **through** that node is the longest downward path on its left plus the longest downward path on its right. Track the best value seen over all nodes.

---

## Problem Statement

Given the root of a binary tree, return the **diameter**: the length of the longest path between any two nodes. The length is the number of **edges**, not nodes.

| Tree (level order) | Answer | Longest path |
|---|---|---|
| `[1,2,3,4,5]` | `3` | `4 → 2 → 1 → 3` (or `5 → 2 → 1 → 3`) |
| `[1,2]` | `1` | `2 → 1` |
| `[1,2,null,3,4,5,null,null,6]` | `4` | `5 → 3 → 2 → 4 → 6` (root not included) |

---

## Core Concepts

### Concept 1: The path need not include the root

```mermaid
graph TD
    A["1"] --> B["2"]
    B --> C["3"]
    B --> D["4"]
    C --> E["5"]
    D --> F["6"]
```

The longest path is `5 → 3 → 2 → 4 → 6` (4 edges) and it skips node `1`. So every node must be considered as the "top" of a path.

### Concept 2: Path through one node
For any node, the longest path passing through it is:

`longest path in left subtree + longest path in right subtree`

```mermaid
flowchart TD
    N["node"] --> L["left: longest downward path = L"]
    N --> R["right: longest downward path = R"]
    L --> S["diameter through node = L + R"]
    R --> S
```

Lengths here are counted in nodes of the downward path; adding the two sides gives the number of edges through the node.

### Concept 3: Why the method itself cannot be reused
The given method returns the *diameter* of a subtree. But the parent needs the *longest downward path* from the child, which is a different value. For the subtree rooted at `2` in `[1,2,3,4,5]`, the diameter is `2` (`4 → 2 → 5`), but the parent needs the longest path going down, which is `2` nodes (`2 → 4`).

So a second helper method is needed.

### Concept 4: The helper returns the downward path
`longestPath(node)` returns the longest path (in nodes) that starts at `node` and goes down.

- `null` → `0`
- otherwise → `max(leftPath, rightPath) + 1` (the `+ 1` counts the node itself, so the parent can use it)

### Concept 5: Update the answer as a side effect
At each node, also compute `leftPath + rightPath` and keep the maximum in a field `diameter`. The helper returns one value (for the parent) and records another (the answer).

```mermaid
flowchart TD
    A["longestPath(node)"] --> B{"node is null?"}
    B -- Yes --> C["return 0"]
    B -- No --> D["leftPath = longestPath(node.left)"]
    D --> E["rightPath = longestPath(node.right)"]
    E --> F["diameter = max(diameter, leftPath + rightPath)"]
    F --> G["return max(leftPath, rightPath) + 1"]
```

---

## Approach 1: Single Pass with a Running Maximum

1. Keep a field `int diameter = 0`.
2. `diameterOfBinaryTree(root)` calls `longestPath(root)` and returns `diameter`.
3. In `longestPath`:
   - `null` → return `0`.
   - Get `leftPath` and `rightPath` recursively.
   - `diameter = Math.max(diameter, leftPath + rightPath)`.
   - Return `Math.max(leftPath, rightPath) + 1`.

Each node is visited once.

---

## Approach 2: Brute Force (Bonus)

For every node, compute the depth of its left and right subtrees from scratch, then take the best of:
- the path through this node: `depth(left) + depth(right)`
- the diameter inside the left subtree
- the diameter inside the right subtree

It is correct, but `depth` is recomputed for the same nodes again and again, so it is slower on deep trees.

---

## Worked Examples

### Example 1: `[1,2,3,4,5]` → `3`

```mermaid
graph TD
    A["1"] --> B["2"]
    A --> C["3"]
    B --> D["4"]
    B --> E["5"]
```

| Node | leftPath | rightPath | leftPath + rightPath | diameter so far | returns |
|---|---|---|---|---|---|
| 4 | 0 | 0 | 0 | 0 | 1 |
| 5 | 0 | 0 | 0 | 0 | 1 |
| 2 | 1 | 1 | 2 | 2 | 2 |
| 3 | 0 | 0 | 0 | 2 | 1 |
| 1 | 2 | 1 | 3 | 3 | 3 |

Result: **3** ✅

### Call order for node `1`

```mermaid
sequenceDiagram
    participant N1 as node 1
    participant N2 as node 2
    participant N3 as node 3
    N1->>N2: longestPath(left)
    Note over N2: children give 1 and 1, diameter = 2
    N2-->>N1: returns 2
    N1->>N3: longestPath(right)
    N3-->>N1: returns 1
    Note over N1: 2 + 1 = 3, diameter = 3
```

### Example 2: `[1,2]` → `1`
Node `2` gives `0 + 0`. Node `1` has `leftPath = 1`, `rightPath = 0`, so `diameter = 1` ✅

### Example 3: `[1]` → `0`
A single node has no edges ✅

### Example 4: `[]` → `0`
An empty tree returns `0` ✅

### Example 5: `[1,2,null,3,4,5,null,null,6]` → `4`
The diagram is the one in Concept 1.

| Node | leftPath | rightPath | sum | diameter so far |
|---|---|---|---|---|
| 5 | 0 | 0 | 0 | 0 |
| 6 | 0 | 0 | 0 | 0 |
| 3 | 1 | 0 | 1 | 1 |
| 4 | 0 | 1 | 1 | 1 |
| 2 | 2 | 2 | 4 | 4 |
| 1 | 3 | 0 | 3 | 4 |

The best path goes through `2`, not the root. Result: **4** ✅

### Example 6: `[1,null,2,null,3]` → `2`
A skewed tree: the diameter is the whole chain, `1 → 2 → 3` = 2 edges ✅

---

## Code

### Approach 1 – Single pass

```java
private int diameter = 0;

public int diameterOfBinaryTree(TreeNode root) {
    longestPath(root);
    return diameter;
}

private int longestPath(TreeNode root) {
    if (root == null) {
        return 0;
    }
    int leftPath = longestPath(root.left);
    int rightPath = longestPath(root.right);
    diameter = Math.max(diameter, leftPath + rightPath);
    return Math.max(leftPath, rightPath) + 1;
}
```

### Approach 2 – Brute force

```java
public int diameterOfBinaryTree(TreeNode root) {
    if (root == null) {
        return 0;
    }
    int throughRoot = depth(root.left) + depth(root.right);
    int inLeft = diameterOfBinaryTree(root.left);
    int inRight = diameterOfBinaryTree(root.right);
    return Math.max(throughRoot, Math.max(inLeft, inRight));
}

private int depth(TreeNode root) {
    if (root == null) {
        return 0;
    }
    return Math.max(depth(root.left), depth(root.right)) + 1;
}
```

### Output of the demo

Trees are written in level order, with `null` for a missing child.

```text
[1, 2, 3, 4, 5] -> 3 (approaches agree: true)
[1, 2] -> 1 (approaches agree: true)
[1] -> 0 (approaches agree: true)
[] -> 0 (approaches agree: true)
[1, 2, null, 3, 4, 5, null, null, 6] -> 4 (approaches agree: true)
[1, null, 2, null, 3] -> 2 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Single pass | `O(n)` | `O(h)`, `O(n)` worst case |
| Brute force | `O(n^2)` worst case | `O(h)`, `O(n)` worst case |

- Single pass: every node is visited once, so the time is `O(n)`.
- The recursion stack is as deep as the tree is high. For a skewed tree `h = n`, so the worst-case space is `O(n)`; for a balanced tree it is `O(log n)`.
- Brute force: `depth` walks a whole subtree at every node, which gives `O(n^2)` on a skewed tree.

---

## Tips & Tricks

- When the question asks for one value but the recursion needs another, write a separate helper.
- Let the helper return what the **parent** needs, and store what the **answer** needs in a field.
- Count edges, not nodes: the sum `leftPath + rightPath` of node-counted downward paths is exactly the edge count through the node.
- Check every node as the possible top of the path, not only the root.
- Reset the field at the start of each call if the same object is reused for several trees.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 104 – Maximum Depth of Binary Tree | the basic height recursion used here |
| LeetCode 110 – Balanced Binary Tree | compare left and right heights at every node |
| LeetCode 124 – Binary Tree Maximum Path Sum | same pattern with values instead of lengths |
| LeetCode 687 – Longest Univalue Path | longest path with equal values |
| LeetCode 1522 – Diameter of N-Ary Tree | extend the idea to many children |
| LeetCode 1448 – Count Good Nodes in Binary Tree | carrying extra information through recursion |

---

## Common Mistakes to Avoid

- **Returning the diameter from the helper** – the parent needs the longest downward path, not the diameter.
- **Assuming the path goes through the root** – the best path can sit entirely inside a subtree.
- **Forgetting the `+ 1`** in the return value – the parent would not count the edge to this node.
- **Returning `leftPath + rightPath` upward** – a path cannot branch in both directions when extended by the parent.
- **Counting nodes instead of edges** – a single node has diameter `0`.
- **Not updating `diameter` at every node** – updating only at the root misses paths inside subtrees.

---

## Summary

- Diameter = longest path (in edges) between any two nodes; it may skip the root.
- A helper returns the longest downward path: `null → 0`, else `max(left, right) + 1`.
- At every node, `diameter = max(diameter, leftPath + rightPath)`.
- The answer is the stored `diameter`.
- Time `O(n)`, space `O(h)` for the recursion (`O(n)` worst case).

