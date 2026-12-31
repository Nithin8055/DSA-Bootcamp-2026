# LeetCode 100 – Same Tree

**Video Link:** https://www.youtube.com/watch?v=l0V54xO3Yj0
**Video Title:** LeetCode 100: Same Tree

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Recursion](#approach-1-recursion)
5. [Approach 2: Iterative DFS with a Stack (Bonus)](#approach-2-iterative-dfs-with-a-stack-bonus)
6. [Approach 3: Iterative BFS with a Queue (Bonus)](#approach-3-iterative-bfs-with-a-queue-bonus)
7. [Worked Examples](#worked-examples)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Same_Tree_Complete_Guide.md` – this guide
- `SameTree.java` – combined demo running all three approaches
- `SameTreeRecursive.java` – standalone recursive solution
- `SameTreeIterativeStack.java` – standalone iterative DFS solution
- `SameTreeIterativeQueue.java` – standalone iterative BFS solution

```powershell
javac SameTreeRecursive.java
java SameTreeRecursive
```

---

## Introduction

Given the roots of two binary trees, decide whether the trees are identical. This is a classic **recursion on trees** problem: break the big question into the same question on smaller subtrees. Nothing more complicated is needed.

---

## Problem Statement

Given the roots of two binary trees `p` and `q`, return `true` if they are the **same**, otherwise `false`. Two trees are the same when they have the **same structure** and every pair of corresponding nodes has the **same value**.

| `p` (level order) | `q` (level order) | Result | Why |
|---|---|---|---|
| `[1,2,3]` | `[1,2,3]` | `true` | identical |
| `[1,2]` | `[1,null,2]` | `false` | same values, different structure |
| `[1,2,1]` | `[1,1,2]` | `false` | same structure, different values |

---

## Core Concepts

### Concept 1: Check root, then left, then right
Handle the roots first, then ask the same question of the left subtrees and of the right subtrees.

```mermaid
flowchart TD
    A["isSameTree(a, b)"] --> B["compare the roots"]
    A --> C["isSameTree(a.left, b.left)"]
    A --> D["isSameTree(a.right, b.right)"]
    B --> E["answer = roots match AND left AND right"]
    C --> E
    D --> E
```

### Concept 2: Base cases for the roots
Look at the two nodes `a` and `b` only:

| Situation | Return |
|---|---|
| both `null` | `true` |
| exactly one `null` | `false` (their children need not be checked) |
| both exist, `a.val != b.val` | `false` |
| both exist, values equal | depends on the subtrees |

```mermaid
flowchart TD
    A["a and b"] --> B{"both null?"}
    B -- Yes --> C["return true"]
    B -- No --> D{"one of them null?"}
    D -- Yes --> E["return false"]
    D -- No --> F{"a.val != b.val?"}
    F -- Yes --> G["return false"]
    F -- No --> H["check left and right"]
```

### Concept 3: Equal roots are not enough
Matching roots do not mean the answer is `true`. The left and right subtrees still have to be checked, and **both** answers must be `true`, so they are joined with `&&`.

### Concept 4: Only three nodes matter at a time
However big the trees are, one call looks at one pair of nodes and delegates the rest. The recursion takes care of the millions of other nodes.

---

## Approach 1: Recursion

1. If both nodes are `null`, return `true`.
2. If only one is `null`, return `false`.
3. If the values differ, return `false`.
4. Compute `leftAnswer = isSameTree(a.left, b.left)` and `rightAnswer = isSameTree(a.right, b.right)`.
5. Return `leftAnswer && rightAnswer`.

---

## Approach 2: Iterative DFS with a Stack (Bonus)

Keep pairs of nodes that must match.

1. Push `a` and `b`.
2. Pop a pair. If both are `null`, continue.
3. If only one is `null` or the values differ, return `false`.
4. Push the left pair and the right pair.
5. If the stack empties, return `true`.

---

## Approach 3: Iterative BFS with a Queue (Bonus)

Same idea as Approach 2, but with a queue, so the trees are compared level by level. Enqueue each pair of children in the same order and poll them two at a time.

---

## Worked Examples

### Example 1: `[1,2,3]` vs `[1,2,3]`

```mermaid
graph TD
    subgraph P
    P1["1"] --> P2["2"]
    P1 --> P3["3"]
    end
    subgraph Q
    Q1["1"] --> Q2["2"]
    Q1 --> Q3["3"]
    end
```

```mermaid
sequenceDiagram
    participant R as roots 1 and 1
    participant L as left 2 and 2
    participant Rt as right 3 and 3
    R->>L: isSameTree(2, 2)
    Note over L: children are null and null, so true
    L-->>R: true
    R->>Rt: isSameTree(3, 3)
    Note over Rt: children are null and null, so true
    Rt-->>R: true
    Note over R: true AND true gives true
```

Result: `true` ✅

### Example 2: `[1,2]` vs `[1,null,2]`
- Roots `1` and `1` match.
- Left: `2` vs `null` → exactly one is `null` → `false`.
- The final answer is `false AND ...` → `false`.

Result: `false` ✅ (same values, different structure)

### Example 3: `[1,2,1]` vs `[1,1,2]`
- Roots `1` and `1` match.
- Left: `2` vs `1` → values differ → `false`.

Result: `false` ✅

### Example 4: `[]` vs `[]`
Both roots are `null` → `true` ✅

### Example 5: `[]` vs `[1]`
One root is `null`, the other is not → `false` ✅

### Example 6: `[1]` vs `[1]`
Roots match, both children pairs are `null`/`null` → `true` ✅

### Example 7: `[1,2,3]` vs `[1,2,4]`
Roots and the left subtrees match, but on the right `3 != 4` → `false` ✅

---

## Code

### Approach 1 – Recursion

```java
public boolean isSameTree(TreeNode a, TreeNode b) {
    if (a == null && b == null) {
        return true;                 // both empty
    }
    if (a == null || b == null) {
        return false;                // only one is empty
    }
    if (a.val != b.val) {
        return false;                // roots differ
    }
    boolean leftAnswer = isSameTree(a.left, b.left);
    boolean rightAnswer = isSameTree(a.right, b.right);
    return leftAnswer && rightAnswer;
}
```

### Approach 2 – Iterative DFS

```java
public static boolean isSameTree(TreeNode a, TreeNode b) {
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
```

### Approach 3 – Iterative BFS

```java
public static boolean isSameTree(TreeNode a, TreeNode b) {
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
```

`LinkedList` is used for the queue because it allows `null` elements, unlike `ArrayDeque`.

### Output of the demo

Trees are written in level order, with `null` for a missing child.

```text
[1, 2, 3] vs [1, 2, 3] -> true (approaches agree: true)
[1, 2] vs [1, null, 2] -> false (approaches agree: true)
[1, 2, 1] vs [1, 1, 2] -> false (approaches agree: true)
[] vs [] -> true (approaches agree: true)
[] vs [1] -> false (approaches agree: true)
[1] vs [1] -> true (approaches agree: true)
[1, 2, 3] vs [1, 2, 4] -> false (approaches agree: true)
```

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Recursion | `O(n)` | `O(h)` |
| Iterative DFS | `O(n)` | `O(n)` |
| Iterative BFS | `O(n)` | `O(n)` |

- Every node is visited at most once, so the time is `O(n)`, where `n` is the number of nodes in the smaller tree (the comparison stops at the first mismatch).
- The recursion stack is as deep as the tree is high, `O(h)`: `O(n)` for a skewed tree and `O(log n)` for a balanced one.
- The iterative versions store pairs of nodes explicitly, which can reach `O(n)`.

---

## Tips & Tricks

- Tree questions: solve for one node and trust the recursion for the children.
- Order the checks: both `null` first, then one `null`, then the values. This guarantees no `NullPointerException` when `.val` is read.
- Join the subtree answers with `&&`: every part must match.
- Return `false` early on a mismatch; there is no need to look at the children.
- The same pattern solves many "compare two trees" problems (symmetric tree, subtree of another tree).

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 101 – Symmetric Tree | compare `a.left` with `b.right` and `a.right` with `b.left` |
| LeetCode 572 – Subtree of Another Tree | run Same Tree at every node |
| LeetCode 226 – Invert Binary Tree | basic recursion on a tree |
| LeetCode 104 – Maximum Depth of Binary Tree | basic recursion on a tree |
| LeetCode 112 – Path Sum | recursion carrying extra information |
| LeetCode 951 – Flip Equivalent Binary Trees | Same Tree with swapped children allowed |

---

## Common Mistakes to Avoid

- **Reading `.val` before the null checks** – this throws a `NullPointerException`.
- **Returning `true` when the roots match** – the subtrees still have to be compared.
- **Using `||` instead of `&&`** – both subtrees must match.
- **Comparing only values** – `[1,2]` and `[1,null,2]` have the same values but different structure.
- **Forgetting the case "one node is `null`"** – this is exactly where the structure differs.
- **Using `ArrayDeque` in the iterative version** – it rejects `null` elements.

---

## Summary

- Two trees are the same if the roots match and the left and right subtrees are the same.
- Base cases: both `null` → `true`; one `null` → `false`; different values → `false`.
- Combine the subtree results with `&&`.
- Iterative DFS or BFS over pairs of nodes gives the same result.
- Time `O(n)`, space `O(h)` for the recursion (`O(n)` worst case).

