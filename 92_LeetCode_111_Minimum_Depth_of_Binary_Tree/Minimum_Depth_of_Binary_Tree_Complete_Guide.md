# LeetCode 111 – Minimum Depth of Binary Tree

**Video Link:** https://www.youtube.com/watch?v=0lXurI-s-pg
**Video Title:** LeetCode 111: Minimum Depth of Binary Tree

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Recursive DFS](#approach-1-recursive-dfs)
5. [Approach 2: Iterative BFS (Bonus)](#approach-2-iterative-bfs-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Minimum_Depth_of_Binary_Tree_Complete_Guide.md` – this guide
- `MinimumDepth.java` – combined demo running both approaches
- `MinimumDepthRecursive.java` – standalone recursive solution
- `MinimumDepthBfs.java` – standalone iterative BFS solution

```powershell
javac MinimumDepthRecursive.java
java MinimumDepthRecursive
```

---

## Introduction

This is the sibling of *Maximum Depth of Binary Tree*, but it has a trap. The minimum depth is measured down to the nearest **leaf**, not to the nearest missing child. A node with only one child is not a leaf, so the empty side must be ignored.

---

## Problem Statement

Given the root of a binary tree, return its **minimum depth**: the number of nodes along the shortest path from the root down to the nearest **leaf**. A leaf is a node with no children.

| Tree (level order) | Answer | Shortest root-to-leaf path |
|---|---|---|
| `[3,9,20,null,null,15,7]` | `2` | `3 → 9` |
| `[2,null,3,null,4,null,5,null,6]` | `5` | `2 → 3 → 4 → 5 → 6` |

---

## Core Concepts

### Concept 1: Depth is measured to a leaf

```mermaid
graph TD
    A["3"] --> B["9 (leaf)"]
    A --> C["20"]
    C --> D["15 (leaf)"]
    C --> E["7 (leaf)"]
```

The maximum depth is `3` (`3 → 20 → 15`) and the minimum depth is `2` (`3 → 9`).

### Concept 2: A node with one child is not a leaf

```mermaid
graph TD
    A["2"] --> B["null"]
    A --> C["3"]
    C --> D["null"]
    C --> E["4"]
```

Node `2` has no left child, but it has a right child, so `2` is **not** a leaf. The empty left side must not count as a path of depth `0`.

### Concept 3: Base cases

| Situation | Return |
|---|---|
| `root == null` | `0` |
| `root.left == null && root.right == null` (a leaf) | `1` |

A single node is both the root and a leaf, so its depth is `1`.

### Concept 4: Solve one node, trust the recursion
Ignore the size of the tree. For one node:
1. `leftDepth` = minimum depth of the left subtree.
2. `rightDepth` = minimum depth of the right subtree.
3. Answer = `Math.min(leftDepth, rightDepth) + 1`.

### Concept 5: Missing child → a very large value
If a child is `null`, use `Integer.MAX_VALUE` for that side. It can never win the `min`, so only a real path is chosen. Both children cannot be missing at this point (that case was handled as a leaf), so the `min` is always a real depth and `+ 1` never overflows.

```mermaid
flowchart TD
    A["minDepth(root)"] --> B{"root is null?"}
    B -- Yes --> C["return 0"]
    B -- No --> D{"leaf? both children null"}
    D -- Yes --> E["return 1"]
    D -- No --> F["leftDepth = MAX_VALUE, rightDepth = MAX_VALUE"]
    F --> G{"left exists?"}
    G -- Yes --> H["leftDepth = minDepth(left)"]
    G -- No --> I["keep MAX_VALUE"]
    H --> J{"right exists?"}
    I --> J
    J -- Yes --> K["rightDepth = minDepth(right)"]
    J -- No --> L["keep MAX_VALUE"]
    K --> M["return min(leftDepth, rightDepth) + 1"]
    L --> M
```

---

## Approach 1: Recursive DFS

1. If `root == null`, return `0`.
2. If both children are `null`, return `1`.
3. Set `leftDepth` and `rightDepth` to `Integer.MAX_VALUE`.
4. If the left child exists, `leftDepth = minDepth(root.left)`. Same for the right.
5. Return `Math.min(leftDepth, rightDepth) + 1`.

### Why the naive version fails
A first attempt is: `return Math.min(minDepth(left), minDepth(right)) + 1`, with `null` returning `0`. For the tree `2 → (null) , 3 → ... ` the missing left child returns `0`, so the answer becomes `0 + 1 = 1`. That treats node `2` as a leaf, which is wrong. Skipping missing children (by giving them `Integer.MAX_VALUE`) fixes it.

```mermaid
flowchart LR
    A["Naive: null returns 0"] --> B["min picks 0"]
    B --> C["node with one child counted as a leaf"]
    C --> D["wrong answer"]
    E["Fix: missing child gets MAX_VALUE"] --> F["min ignores it"]
    F --> G["correct answer"]
```

---

## Approach 2: Iterative BFS (Bonus)

Go through the tree level by level. The first leaf you meet is on the shallowest level, so that level number is the answer.

1. Put the root in a queue, `depth = 1`.
2. For each level, take out every node in the queue.
3. If a node is a leaf, return `depth`.
4. Otherwise add its children to the queue.
5. After the level, `depth++`.

It can stop early and never visits the deeper levels once a leaf is found.

---

## Worked Examples

### Example 1: `[3,9,20,null,null,15,7]` → `2`

```mermaid
sequenceDiagram
    participant N3 as node 3
    participant N9 as node 9
    participant N20 as node 20
    N3->>N9: minDepth(left)
    Note over N9: leaf, returns 1
    N9-->>N3: 1
    N3->>N20: minDepth(right)
    Note over N20: leaves 15 and 7 give 1 and 1, returns 2
    N20-->>N3: 2
    Note over N3: min(1, 2) + 1 = 2
```

Result: **2** ✅

### Example 2: `[2,null,3,null,4,null,5,null,6]` → `5`

```mermaid
graph TD
    A["2"] --> B["3"]
    B --> C["4"]
    C --> D["5"]
    D --> E["6 (leaf)"]
```

Every node has only a right child, so the only leaf is `6`.

| Node | leftDepth | rightDepth | returns |
|---|---|---|---|
| 6 | – | – | 1 (leaf) |
| 5 | MAX | 1 | 2 |
| 4 | MAX | 2 | 3 |
| 3 | MAX | 3 | 4 |
| 2 | MAX | 4 | 5 |

Result: **5** ✅ (the naive version would return `1`)

### Example 3: `[1]` → `1`
The root is a leaf ✅

### Example 4: `[]` → `0`
An empty tree ✅

### Example 5: `[1,2]` → `2`
Node `1` has no right child, so it is not a leaf; the only leaf is `2` ✅

### Example 6: `[1,2,3]` → `2`
Both children are leaves at depth `2` ✅

---

## Code

### Approach 1 – Recursive DFS

```java
public int minDepth(TreeNode root) {
    if (root == null) {
        return 0;
    }
    if (root.left == null && root.right == null) {
        return 1;
    }
    int leftDepth = Integer.MAX_VALUE;
    int rightDepth = Integer.MAX_VALUE;
    if (root.left != null) {
        leftDepth = minDepth(root.left);
    }
    if (root.right != null) {
        rightDepth = minDepth(root.right);
    }
    return Math.min(leftDepth, rightDepth) + 1;
}
```

### Approach 2 – Iterative BFS

```java
public int minDepth(TreeNode root) {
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
```

### Output of the demo

Trees are written in level order, with `null` for a missing child.

```text
[3, 9, 20, null, null, 15, 7] -> 2 (approaches agree: true)
[2, null, 3, null, 4, null, 5, null, 6] -> 5 (approaches agree: true)
[1] -> 1 (approaches agree: true)
[] -> 0 (approaches agree: true)
[1, 2] -> 2 (approaches agree: true)
[1, 2, 3] -> 2 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Recursive DFS | `O(n)` | `O(h)`, `O(n)` worst case |
| Iterative BFS | `O(n)` | `O(w)`, `O(n)` worst case |

- Recursive DFS visits every node once. The stack depth equals the tree height `h`, which is `n` for a skewed tree.
- BFS also visits at most `n` nodes (usually fewer, because it stops at the first leaf). The queue holds at most one level, `w` nodes.

---

## Tips & Tricks

- Minimum depth is about **leaves**, not about missing children.
- Handle the leaf case first, so that only a node with at least one child reaches the `min` step.
- `Integer.MAX_VALUE` is a safe "ignore me" value for a `min`; use `Integer.MIN_VALUE` for a `max`.
- BFS is a natural fit for "nearest" questions because it stops at the first match.
- Test skewed trees such as `[2,null,3,null,4]`; they expose the missing-child bug.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 104 – Maximum Depth of Binary Tree | the same recursion with `max` and no leaf trap |
| LeetCode 112 – Path Sum | root-to-leaf paths; leaf check matters again |
| LeetCode 543 – Diameter of Binary Tree | combine left and right depths at every node |
| LeetCode 110 – Balanced Binary Tree | compare left and right heights |
| LeetCode 102 – Binary Tree Level Order Traversal | the BFS pattern used in Approach 2 |
| LeetCode 513 – Find Bottom Left Tree Value | BFS or DFS by depth |

---

## Common Mistakes to Avoid

- **Returning `0` for a missing child and taking the `min`** – a node with one child is wrongly treated as a leaf.
- **Reusing the maximum-depth code** – `max` hides this problem, `min` does not.
- **Skipping the leaf check** – with both children `null`, `min(MAX, MAX) + 1` overflows to a negative number.
- **Using `Integer.MIN_VALUE` for the missing child** – the `min` would pick it.
- **Forgetting the empty tree** – `root == null` must return `0`.
- **Returning the level index off by one in BFS** – start `depth` at `1` for the root.

---

## Summary

- Minimum depth = nodes on the shortest path from the root to a **leaf**.
- Base cases: `null` → `0`; leaf → `1`.
- For a missing child use `Integer.MAX_VALUE` so it is ignored by `min`.
- Result: `Math.min(leftDepth, rightDepth) + 1`.
- BFS is an alternative that stops at the first leaf.
- Time `O(n)`, space `O(h)` for DFS (`O(n)` worst case).

