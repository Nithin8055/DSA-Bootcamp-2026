# LeetCode 236 – Lowest Common Ancestor of a Binary Tree

**Video Link:** https://www.youtube.com/watch?v=K_oNnoUeDJE
**Video Title:** LeetCode 236: Lowest Common Ancestor of a Binary Tree

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concepts](#core-concepts)
4. [Approach 1: Recursive DFS](#approach-1-recursive-dfs)
5. [Approach 2: Parent Map (Bonus)](#approach-2-parent-map-bonus)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Lowest_Common_Ancestor_Complete_Guide.md` – this guide
- `LowestCommonAncestor.java` – combined demo running both approaches
- `LowestCommonAncestorRecursive.java` – standalone recursive solution
- `LowestCommonAncestorParentMap.java` – standalone parent-map solution

```powershell
javac LowestCommonAncestorRecursive.java
java LowestCommonAncestorRecursive
```

---

## Introduction

The lowest common ancestor (LCA) of two nodes is the deepest node that has both of them in its subtree. The recursive solution works by solving the problem for just one node with its two subtrees, and letting recursion handle the rest.

---

## Problem Statement

Given the root of a binary tree and two different nodes `p` and `q`, return their **lowest common ancestor**. A node is allowed to be a descendant of itself.

All values are unique, and both `p` and `q` exist in the tree.

Example tree: `[3,5,1,6,2,0,8,null,null,7,4]`

```mermaid
graph TD
    A["3"] --> B["5"]
    A --> C["1"]
    B --> D["6"]
    B --> E["2"]
    C --> F["0"]
    C --> G["8"]
    E --> H["7"]
    E --> I["4"]
```

| p | q | Answer | Why |
|---|---|---|---|
| `5` | `1` | `3` | they sit in different subtrees of `3` |
| `5` | `4` | `5` | `4` is below `5`, and a node is its own ancestor |
| `6` | `4` | `5` | both are in the subtree of `5`, and `5` is the lowest such node |

---

## Core Concepts

### Concept 1: Ancestor
Node `a` is an ancestor of `x` if `x` is in the subtree of `a`. Here `5` is an ancestor of `6`, `2`, `7` and `4`. The problem also counts a node as an ancestor of itself.

### Concept 2: A node can be its own ancestor
For `p = 5`, `q = 4`: `5` is an ancestor of `4` and of itself, so the common ancestors are `5` and `3`; the lowest is `5`.

### Concept 3: Solve for one node
Forget the whole tree. Look at one node `root`, with its left and right subtrees. There are four situations:

```mermaid
flowchart TD
    A["lowestCommonAncestor(root, p, q)"] --> B{"root is null?"}
    B -- Yes --> C["return null"]
    B -- No --> D{"root is p or q?"}
    D -- Yes --> E["return root"]
    D -- No --> F["leftAnswer = search in root.left"]
    F --> G["rightAnswer = search in root.right"]
    G --> H{"leftAnswer is null?"}
    H -- Yes --> I["return rightAnswer"]
    H -- No --> J{"rightAnswer is null?"}
    J -- Yes --> K["return leftAnswer"]
    J -- No --> L["return root"]
```

### Concept 4: Why returning `root` early is correct
If `root` equals `p` or `q`, the answer for this subtree is `root`:
- If the other node is below it, `root` is the LCA (a node may be its own ancestor).
- If the other node is elsewhere, the parent will combine this result with the other side.

Nothing below `root` needs to be examined.

### Concept 5: What the answers mean
A non-null `leftAnswer` means "`p` or `q` (or their LCA) was found in the left subtree".

| leftAnswer | rightAnswer | Meaning | Return |
|---|---|---|---|
| null | null | neither node is below | `null` (returning `rightAnswer` gives the same result) |
| null | found | everything is in the right subtree | `rightAnswer` |
| found | null | everything is in the left subtree | `leftAnswer` |
| found | found | `p` is on one side, `q` on the other | `root` |

When both sides find something, `p` and `q` are in different subtrees, so this node is the lowest one that has both.

---

## Approach 1: Recursive DFS

1. If `root == null`, return `null`.
2. If `root == p` or `root == q`, return `root`.
3. `leftAnswer = lowestCommonAncestor(root.left, p, q)`.
4. `rightAnswer = lowestCommonAncestor(root.right, p, q)`.
5. If `leftAnswer == null`, return `rightAnswer`.
6. If `rightAnswer == null`, return `leftAnswer`.
7. Otherwise return `root`.

The comparison is by node reference, not by value.

---

## Approach 2: Parent Map (Bonus)

1. Walk the tree and remember the parent of every node, stopping once both `p` and `q` have been seen.
2. Put `p` and all of its ancestors (including `p`) into a set.
3. Start at `q` and climb through the parents until the current node is in the set.
4. That node is the LCA.

It uses more memory, but it is easy to picture: two nodes climbing up until their paths meet.

---

## Worked Examples

### Example 1: `p = 5`, `q = 1` → `3`

```mermaid
sequenceDiagram
    participant N3 as node 3
    participant N5 as node 5
    participant N1 as node 1
    N3->>N5: search left
    Note over N5: 5 is p, returns 5
    N5-->>N3: leftAnswer = 5
    N3->>N1: search right
    Note over N1: 1 is q, returns 1
    N1-->>N3: rightAnswer = 1
    Note over N3: both found, returns 3
```

Result: **3** ✅

### Example 2: `p = 5`, `q = 4` → `5`

```mermaid
sequenceDiagram
    participant N3 as node 3
    participant N5 as node 5
    participant N1 as node 1
    N3->>N5: search left
    Note over N5: 5 is p, returns 5 immediately
    N5-->>N3: leftAnswer = 5
    N3->>N1: search right
    Note over N1: subtree of 1 has neither node, returns null
    N1-->>N3: rightAnswer = null
    Note over N3: returns leftAnswer = 5
```

Node `5` returns early without looking at `4`, and that is still correct, because `4` is below `5`. Result: **5** ✅

### Example 3: `p = 6`, `q = 4` → `5`

```mermaid
graph TD
    A["3: left = 5, right = null, returns 5"] --> B["5: left = 6, right = 4, returns 5"]
    A --> C["1: null"]
    B --> D["6 is p: returns 6"]
    B --> E["2: left = null, right = 4, returns 4"]
    E --> F["7: null"]
    E --> G["4 is q: returns 4"]
```

At node `5`, the left side finds `6` and the right side finds `4`, so `5` is returned. Node `3` has only the left answer and passes it up. Result: **5** ✅

### Example 4: `p = 6`, `q = 8` → `3`
Left subtree returns `6`, right subtree returns `8`, so the root `3` is the answer ✅

### Example 5: `p = 7`, `q = 4` → `2`
Both are children of `2`; node `2` gets `7` and `4` from its two sides and returns itself ✅

### Example 6: `p = 3`, `q = 8` → `3`
The root equals `p`, so it is returned immediately ✅

### Example 7: tree `[1,2]`, `p = 1`, `q = 2` → `1`
The root is `p`, so the answer is `1` ✅

---

## Code

### Approach 1 – Recursive DFS

```java
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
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
```

### Approach 2 – Parent map

```java
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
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
```

### Output of the demo

```text
p=5, q=1 -> 3 (approaches agree: true)
p=5, q=4 -> 5 (approaches agree: true)
p=6, q=4 -> 5 (approaches agree: true)
p=6, q=8 -> 3 (approaches agree: true)
p=7, q=4 -> 2 (approaches agree: true)
p=3, q=8 -> 3 (approaches agree: true)
tree [1, 2], p=1, q=2 -> 1 (approaches agree: true)
```

The first six rows use the tree `[3,5,1,6,2,0,8,null,null,7,4]`.

---

## Complexity

| Approach | Time | Space |
|---|---|---|
| Recursive DFS | `O(n)` | `O(h)`, `O(n)` worst case |
| Parent map | `O(n)` | `O(n)` |

- Recursive DFS visits each node at most once; the recursion stack is as deep as the tree is high.
- The parent map stores one entry per node, and the ancestor set can hold up to `n` nodes.

---

## Tips & Tricks

- Reduce the problem to a single node with two subtrees, then trust recursion for the rest.
- Return the node itself as soon as it matches `p` or `q`; this handles "a node is its own ancestor" for free.
- Think of a non-null return as "I found something in here".
- Compare nodes with `==` (reference), not values.
- Exactly one of the four cases (null, match, one side, both sides) applies at each node.

---

## Practice Problems

| Problem | Idea |
|---|---|
| LeetCode 235 – LCA of a Binary Search Tree | use the BST ordering to go left or right |
| LeetCode 1644 – LCA of a Binary Tree II | `p` or `q` may be missing |
| LeetCode 1650 – LCA of a Binary Tree III | nodes have parent pointers |
| LeetCode 1676 – LCA of a Binary Tree IV | many target nodes |
| LeetCode 543 – Diameter of Binary Tree | combining left and right answers at a node |
| LeetCode 104 – Maximum Depth of Binary Tree | basic tree recursion |

---

## Common Mistakes to Avoid

- **Comparing values instead of node references** – works only if values are unique; use `==` on nodes.
- **Not returning early when `root` equals `p` or `q`** – the "node is its own ancestor" case would break.
- **Returning `root` when only one side is non-null** – that side's answer must be passed up.
- **Forgetting the `null` base case** – leads to a `NullPointerException`.
- **Searching for a value instead of a node** – the method receives nodes, not numbers.
- **Thinking `p` must be on the left and `q` on the right** – either may be on either side.

---

## Summary

- The LCA is the lowest node that has both `p` and `q` in its subtree; a node may be its own ancestor.
- Base cases: `null` → `null`; `root == p` or `root == q` → `root`.
- Search both subtrees. If both return something, the current node is the answer; otherwise pass up the non-null result.
- A parent map is an alternative that climbs from both nodes until the paths meet.
- Time `O(n)`, space `O(h)` for recursion (`O(n)` worst case).


