# LeetCode 24 – Swap Nodes in Pairs

**Video Link:** https://www.youtube.com/watch?v=SyIczLcZPjQ
**Video Title:** Mastering LeetCode 24: Swap Nodes in Pairs | Algorithm Explained

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Approach 1: Recursive](#approach-1-recursive)
4. [Approach 2: Iterative](#approach-2-iterative)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Swap_Nodes_in_Pairs_Complete_Guide.md` – this guide
- `SwapNodesInPairs.java` – runnable solution with `main` (both approaches)
- `SwapNodesInPairsRecursive.java` – standalone recursive approach
- `SwapNodesInPairsIterative.java` – standalone iterative approach

---

## Introduction
This problem is a close relative of **Reverse Linked List (LeetCode 206)**, but instead of reversing the whole list, we reverse it **in pairs**. The task is to change the **links between nodes**, never the values stored in them.

---

## Problem Statement
Given a linked list, swap every two adjacent nodes and return its head. You must solve it **without modifying the values** in the nodes (only the nodes themselves may be rearranged).

| Input | Output |
|---|---|
| `1 → 2 → 3 → 4` | `2 → 1 → 4 → 3` |
| `[]` | `[]` |
| `1` | `1` |
| `1 → 2 → 3` | `2 → 1 → 3` (the leftover last node stays as is) |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3"] --> A4["4"]
    end
```

```mermaid
graph LR
    subgraph After
    B2["2"] --> B1["1"] --> B4["4"] --> B3["3"]
    end
```

---

## Approach 1: Recursive
Break the big problem into a smaller one, and **trust** the function to solve the smaller one.

1. **Base case:** if `head == null` or `head.next == null`, there are fewer than two nodes → nothing to swap, return `head`.
2. Take the first two nodes: `head` (say `1`) and `newHead = head.next` (say `2`).
3. Recursively swap the rest of the list **starting from the third node**: `head.next = swapPairs(head.next.next)`. The returned head of the swapped remainder becomes what `1` now points to.
4. Point the second node back at the first: `newHead.next = head`.
5. Return `newHead`, which is the new head of this pair.

Order matters: `newHead` must be saved **before** `head.next` is overwritten in step 3, because the link to `2` is lost otherwise.

```mermaid
flowchart TD
    A["swapPairs(head)"] --> B{"head == null or head.next == null?"}
    B -- Yes --> C["return head"]
    B -- No --> D["newHead = head.next"]
    D --> E["head.next = swapPairs(head.next.next)"]
    E --> F["newHead.next = head"]
    F --> G["return newHead"]
```

```mermaid
sequenceDiagram
    participant S1 as swapPairs(1)
    participant S3 as swapPairs(3)
    participant S5 as swapPairs(null)
    S1->>S3: swapPairs(1.next.next = 3)
    S3->>S5: swapPairs(3.next.next = null)
    S5-->>S3: null (base case)
    Note over S3: 3.next = null, 4.next = 3
    S3-->>S1: returns 4
    Note over S1: 1.next = 4, 2.next = 1
    S1-->>S1: returns 2
```

---

## Approach 2: Iterative
Walk through the list two nodes at a time, using two pointers:

- `previous` – the first node of the current pair.
- `current` – the second node of the current pair (`previous.next`).

Because the new head of the whole list is the **second** node, set `head = current` up front.

For each pair:
1. Save `nextPair = current.next` (the node after the pair).
2. Flip the pair: `current.next = previous`.
3. Connect `previous` to what follows:
   - If `nextPair` is `null` (no more nodes) or `nextPair.next` is `null` (only one node left, which stays unpaired), set `previous.next = nextPair` and stop.
   - Otherwise there is another full pair `nextPair`, `nextPair.next`. The first node of this pair is `previous`, which should end up pointing to the **second** node of the next pair (since that pair will be swapped): `previous.next = nextPair.next`. Then advance: `previous = nextPair`, `current = nextPair.next`.

The odd-length case (a lone last node) is handled by the stop condition above — that node is simply left linked in place.

```mermaid
flowchart TD
    S["if head == null or head.next == null: return head"] --> I["previous = head, current = head.next, head = current"]
    I --> L{"current != null?"}
    L -- No --> R["return head"]
    L -- Yes --> A["nextPair = current.next; current.next = previous"]
    A --> Q{"nextPair == null or nextPair.next == null?"}
    Q -- Yes --> E["previous.next = nextPair; stop"]
    E --> R
    Q -- No --> F["previous.next = nextPair.next"]
    F --> G["previous = nextPair; current = nextPair.next"]
    G --> L
```

---

## Worked Examples
**Recursive**, list `1 → 2 → 3 → 4`:

| Call | head | newHead | Action | Returns |
|---|---|---|---|---|
| `swapPairs(1)` | 1 | 2 | calls `swapPairs(3)` | — |
| `swapPairs(3)` | 3 | 4 | calls `swapPairs(null)` → `null` | — |
| back in `swapPairs(3)` | 3 | 4 | `3.next = null`, `4.next = 3` | `4` |
| back in `swapPairs(1)` | 1 | 2 | `1.next = 4`, `2.next = 1` | `2` |

Result: `2 → 1 → 4 → 3`.

**Iterative**, list `1 → 2 → 3 → 4`:

| Step | previous | current | nextPair | Action | List state |
|---|---|---|---|---|---|
| init | 1 | 2 | — | `head = 2` | — |
| 1 | 1 | 2 | 3 | `2.next = 1`; `nextPair.next` (4) exists → `1.next = 4`; move on | `2 → 1 → 4`, `3 → 4` |
| 2 | 3 | 4 | null | `4.next = 3`; `nextPair` null → `3.next = null`; stop | `2 → 1 → 4 → 3` |

**Iterative**, odd list `1 → 2 → 3`:

| Step | previous | current | nextPair | Action |
|---|---|---|---|---|
| init | 1 | 2 | — | `head = 2` |
| 1 | 1 | 2 | 3 | `2.next = 1`; `nextPair.next` is null → `1.next = 3`; stop |

Result: `2 → 1 → 3`.

---

## Code

### ListNode definition
```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) {
        val = x;
        next = null;
    }
}
```

### Approach 1 – Recursive
```java
public static ListNode swapPairsRecursive(ListNode head) {
    if (head == null || head.next == null) {
        return head;
    }

    ListNode newHead = head.next;
    head.next = swapPairsRecursive(head.next.next);
    newHead.next = head;
    return newHead;
}
```

### Approach 2 – Iterative
```java
public static ListNode swapPairsIterative(ListNode head) {
    if (head == null || head.next == null) {
        return head;
    }

    ListNode previous = head;
    ListNode current = head.next;
    head = current;

    while (current != null) {
        ListNode nextPair = current.next;
        current.next = previous;

        if (nextPair == null || nextPair.next == null) {
            previous.next = nextPair;
            break;
        }

        previous.next = nextPair.next;
        previous = nextPair;
        current = nextPair.next;
    }
    return head;
}
```

Run:
```bash
javac SwapNodesInPairs.java
java SwapNodesInPairs
```
Expected output:
```
2 1 4 3
(empty)
1
2 1 3
2 1 4 3 6 5
```

---

## Complexity
Let `n` = number of nodes.

| | Recursive | Iterative |
|---|---|---|
| Time | **O(n)** — each node is handled once | **O(n)** — each node is handled once |
| Space | **O(n)** — recursion call stack (about `n/2` frames) | **O(1)** — only a few pointers (references, not copies of nodes) |

---

## Tips & Tricks
- The base case is the same for both approaches: an empty list or a single node needs no swapping.
- In the recursive version, save `newHead = head.next` **before** reassigning `head.next`.
- The recursive version needs less code; the iterative version saves memory.
- The new head of the whole list is always the **second** node of the first pair.
- Pointers in the iterative version are just references, so they take constant space.

---

## Practice Problems
- LeetCode 206 – Reverse Linked List
- LeetCode 25 – Reverse Nodes in k-Group
- LeetCode 92 – Reverse Linked List II
- LeetCode 143 – Reorder List

---

## Common Mistakes to Avoid
- Overwriting `head.next` before saving the second node, which loses the reference to it.
- Forgetting the odd-length case, where the last node has no partner and must stay linked correctly.
- Not updating the head: after swapping, the original head is no longer first.
- Swapping node **values** instead of relinking the nodes, which the problem forbids.

---

## Summary
- Swap Nodes in Pairs reverses a linked list two nodes at a time by relinking nodes.
- **Recursive:** swap the first pair and let the recursion handle the rest; O(n) time, O(n) stack space.
- **Iterative:** walk pair by pair with `previous` and `current`, stopping cleanly for odd lengths; O(n) time, O(1) space.

