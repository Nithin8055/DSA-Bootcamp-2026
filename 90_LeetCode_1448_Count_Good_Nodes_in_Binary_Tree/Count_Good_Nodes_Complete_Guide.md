# LeetCode 1448 – Count Good Nodes in Binary Tree

**Video Link:** https://www.youtube.com/watch?v=XzKoa5G0WnU
**Video Title:** LeetCode 1448: Count Good Nodes in Binary Tree

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Recursive DFS](#approach-1-recursive-dfs)
5. [Approach 2: Iterative DFS with a Stack (Bonus)](#approach-2-iterative-dfs-with-a-stack-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Count_Good_Nodes_Complete_Guide.md` – this guide
- `GoodNodes.java` – combined demo running both approaches
- `GoodNodesRecursive.java` – standalone recursive solution
- `GoodNodesIterativeStack.java` – standalone iterative DFS solution

```powershell
javac GoodNodesRecursive.java
java GoodNodesRecursive
```

---

## Introduction

A node is *good* if no node on the path from the root down to it has a larger value. The trick is to carry "the largest value seen so far on this path" down the recursion and compare every node against it.

---

## Problem Statement

Given the root of a binary tree, a node `x` is **good** if, on the path from the root to `x`, there is no node with a value **greater than** `x`. Return the number of good nodes.

| Tree (level order) | Answer | Why |
|---|---|---|
| `[3,1,4,3,null,1,5]` | `4` | good nodes: `3` (root), `4`, `3` (under 1), `5` |
| `[3,3,null,4,2]` | `3` | good nodes: `3`, `3`, `4`; node `2` has `3` and `4` above it |
| `[1]` | `1` | the root is always good |

Equal values are fine: a node equal to the path maximum is still good.

---

## Core Concepts

### Concept 1: What "good" means
Walk from the root to a node `x`. If every value on the way is `<= x`, then `x` is good.

```mermaid
graph TD
    A["3 (root)"] --> B["1"]
    A --> C["4"]
    B --> D["3"]
    C --> E["1"]
    C --> F["5"]
```

| Path | Node | Good? | Reason |
|---|---|---|---|
| 3 → 4 | `4` | Yes | nothing bigger than 4 on the path |
| 3 → 4 → 5 | `5` | Yes | `3` and `4` are smaller |
| 3 → 1 | `1` | No | `3` is bigger |
| 3 → 1 → 3 | `3` | Yes | the largest on the path is `3`, which is equal |
| 3 → 4 → 1 | `1` | No | `3` and `4` are bigger |

The root is **always** good, because its path contains only itself.

### Concept 2: Divide into small problems
Ignore the size of the tree. Think of one node with a left child and a right child:

```mermaid
flowchart TD
    A["helper(root, currentMax)"] --> B["rootAnswer: is root good?"]
    A --> C["leftAnswer = helper(root.left, ...)"]
    A --> D["rightAnswer = helper(root.right, ...)"]
    B --> E["return left + right + root"]
    C --> E
    D --> E
```

### Concept 3: Carry the path maximum
A node cannot decide alone whether it is good; it needs to know the biggest value above it. So we pass an extra parameter `currentMax` into each call.

- Compare `root.val >= currentMax`.
- If true, the node is good, so count `1` and raise `currentMax` to `root.val` for the children.
- If false, keep `currentMax` unchanged.

### Concept 4: Starting value
At the root there is no previous maximum, so the first call passes `Integer.MIN_VALUE`. Every value is `>=` that, so the root is always counted.

### Concept 5: Base case
If the node is `null`, there are no good nodes in it → return `0`.

```mermaid
flowchart TD
    A["helper(node, currentMax)"] --> B{"node is null?"}
    B -- Yes --> C["return 0"]
    B -- No --> D{"node.val >= currentMax?"}
    D -- Yes --> E["rootAnswer = 1, currentMax = node.val"]
    D -- No --> F["rootAnswer = 0"]
    E --> G["recurse on left and right with currentMax"]
    F --> G
```

---

## Approach 1: Recursive DFS

1. Call `helper(root, Integer.MIN_VALUE)`.
2. If the node is `null`, return `0`.
3. If `node.val >= currentMax`, set `rootAnswer = 1` and `currentMax = node.val`.
4. `leftAnswer = helper(node.left, currentMax)`, `rightAnswer = helper(node.right, currentMax)`.
5. Return `leftAnswer + rightAnswer + rootAnswer`.

The helper is needed because the answer function has only `root` as a parameter, but the recursion needs `currentMax` too.

---

## Approach 2: Iterative DFS with a Stack (Bonus)

Store each node together with the path maximum that applies to it.

1. Push `(root, Integer.MIN_VALUE)`.
2. Pop `(node, currentMax)`. If `node.val >= currentMax`, increment the count and update `currentMax`.
3. Push the non-null children with the (updated) `currentMax`.
4. Repeat until the stack is empty.

---

## Worked Examples

### Example 1: `[3,1,4,3,null,1,5]` → `4`

```mermaid
sequenceDiagram
    participant N3 as node 3, max MIN
    participant N1 as node 1, max 3
    participant N3b as node 3, max 3
    participant N4 as node 4, max 3
    participant N1b as node 1, max 4
    participant N5 as node 5, max 4
    Note over N3: 3 >= MIN, good, max becomes 3
    N3->>N1: go left
    Note over N1: 1 < 3, not good
    N1->>N3b: go left
    Note over N3b: 3 >= 3, good
    N3->>N4: go right
    Note over N4: 4 >= 3, good, max becomes 4
    N4->>N1b: go left
    Note over N1b: 1 < 4, not good
    N4->>N5: go right
    Note over N5: 5 >= 4, good
```

Good nodes: `3`, `3`, `4`, `5` → **4** ✅

### Example 2: `[3,3,null,4,2]` → `3`

```mermaid
graph TD
    A["3 (good)"] --> B["3 (good)"]
    B --> C["4 (good)"]
    B --> D["2 (not good)"]
```

- Root `3` is good.
- Left child `3` equals the maximum `3`, so it is good.
- `4 >= 3` is good; `2 < 3` is not.

Result: **3** ✅

### Example 3: `[1]` → `1`
The root is always good ✅

### Example 4: `[]` → `0`
The tree is empty, so there are no nodes ✅

### Example 5: `[5,4,6,null,null,3,7]` → `3`
- `5` good (root), `4` not good (`5` above), `6` good.
- Under `6`: `3` not good, `7` good.

Result: **3** ✅

### Example 6: `[9,null,3,6]` → `1`
Only the root `9` is good; `3` and `6` are both smaller than `9` ✅

---

## Code

### Approach 1 – Recursive DFS

```java
public int goodNodes(TreeNode root) {
    return helper(root, Integer.MIN_VALUE);
}

private int helper(TreeNode root, int currentMax) {
    if (root == null) {
        return 0;
    }
    int rootAnswer = 0;
    if (root.val >= currentMax) {
        rootAnswer = 1;
        currentMax = root.val;
    }
    int leftAnswer = helper(root.left, currentMax);
    int rightAnswer = helper(root.right, currentMax);
    return leftAnswer + rightAnswer + rootAnswer;
}
```

### Approach 2 – Iterative DFS

```java
public int goodNodes(TreeNode root) {
    if (root == null) {
        return 0;
    }
    int count = 0;
    Deque<TreeNode> nodes = new ArrayDeque<>();
    Deque<Integer> maxes = new ArrayDeque<>();
    nodes.push(root);
    maxes.push(Integer.MIN_VALUE);
    while (!nodes.isEmpty()) {
        TreeNode node = nodes.pop();
        int currentMax = maxes.pop();
        if (node.val >= currentMax) {
            count++;
            currentMax = node.val;
        }
        if (node.right != null) {
            nodes.push(node.right);
            maxes.push(currentMax);
        }
        if (node.left != null) {
            nodes.push(node.left);
            maxes.push(currentMax);
        }
    }
    return count;
}
```

### Output of the demo

Trees are written in level order, with `null` for a missing child.

```text
[3, 1, 4, 3, null, 1, 5] -> 4 (approaches agree: true)
[3, 3, null, 4, 2] -> 3 (approaches agree: true)
[1] -> 1 (approaches agree: true)
[] -> 0 (approaches agree: true)
[5, 4, 6, null, null, 3, 7] -> 3 (approaches agree: true)
[9, null, 3, 6] -> 1 (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Recursive DFS | `O(n)` | `O(h)` |
| Iterative DFS | `O(n)` | `O(h)` for balanced, `O(n)` worst case |

- Every node is visited exactly once, so the time is `O(n)`.
- The recursion stack is as deep as the tree is high: `O(h)`, which is `O(n)` for a skewed tree and `O(log n)` for a balanced one. In terms of `n`, the worst-case space is `O(n)`.

---

## Tips & Tricks

- When a node's answer depends on its ancestors, pass that information down as a parameter.
- Use `Integer.MIN_VALUE` as the "nothing seen yet" maximum so the root is always counted.
- Use `>=`, not `>`: equal values are still good.
- Update `currentMax` only when the node is good (the maximum never decreases along a path).
- Because `currentMax` is a primitive passed by value, each branch gets its own copy; there is nothing to undo after returning.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 112 – Path Sum | recursion carrying the remaining sum |
| LeetCode 104 – Maximum Depth of Binary Tree | basic recursion on a tree |
| LeetCode 100 – Same Tree | compare two trees node by node |
| LeetCode 98 – Validate Binary Search Tree | pass down a valid range (min, max) |
| LeetCode 1026 – Maximum Difference Between Node and Ancestor | carry both the min and max of the path |
| LeetCode 437 – Path Sum III | path-based counting with a running sum |

---

## Common Mistakes to Avoid

- **Using `>` instead of `>=`** – a node equal to the path maximum is still good.
- **Starting with `0` as the maximum** – trees can hold negative values, so the root might not be counted. Use `Integer.MIN_VALUE`.
- **Comparing with the parent only** – the comparison is against the maximum of the whole path.
- **Forgetting to update `currentMax`** – deeper nodes would be compared against an outdated maximum.
- **Counting `null` nodes** – the base case must return `0`.
- **Forgetting to add the root's own contribution** – the result is `left + right + rootAnswer`.

---

## Summary

- A node is good when its value is `>=` every value on the path from the root.
- Carry `currentMax` down the recursion, starting at `Integer.MIN_VALUE`.
- Base case: `null` → `0`.
- Result at each node: `leftAnswer + rightAnswer + rootAnswer`.
- Time `O(n)`, space `O(h)` for the recursion (`O(n)` worst case).

