# LeetCode 206 – Reverse Linked List

**Video Link:** https://www.youtube.com/watch?v=3-FsvPDSeeo
**Video Title:** LeetCode 206 | Reverse Linked List

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Approach 1: Iterative (Three Pointers)](#approach-1-iterative-three-pointers)
4. [Approach 2: Recursive](#approach-2-recursive)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Reverse_Linked_List_Complete_Guide.md` – this guide
- `ReverseLinkedList.java` – runnable solution with `main` (both approaches)
- `ReverseLinkedListIterative.java` – standalone iterative approach
- `ReverseLinkedListRecursive.java` – standalone recursive approach

---

## Introduction
Reversing a singly linked list means **reversing the direction of the links**, not swapping the values. Each node's `next` pointer must point to the node that used to come **before** it. The challenge: once you overwrite a node's `next`, you lose access to the rest of the list — so you must save it first.

---

## Problem Statement
Given the `head` of a singly linked list, reverse the list and return the new head.

| Input | Output |
|---|---|
| `1 → 2 → 3` | `3 → 2 → 1` |
| `1 → 2` | `2 → 1` |
| `[]` (empty) | `[]` |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3"] --> A4["null"]
    end
```

```mermaid
graph LR
    subgraph After
    B3["3"] --> B2["2"] --> B1["1"] --> B4["null"]
    end
```

---

## Approach 1: Iterative (Three Pointers)
Use three pointers:

- `previous` – the already-reversed part (starts as `null`, which becomes the new tail's `next`).
- `current` – the node being processed (starts at `head`).
- `next` – a saved reference to `current.next`, so the rest of the list isn't lost when the link is flipped.

Loop **while** `current != null`:
1. `next = current.next` – save the rest of the list.
2. `current.next = previous` – flip the link backwards.
3. `previous = current` – move `previous` one step forward.
4. `current = next` – move `current` one step forward.

When the loop ends, `current` is `null` and `previous` sits on the **last original node**, which is the new head → `return previous`.

```mermaid
flowchart TD
    S["previous = null, current = head"] --> Q{"current != null?"}
    Q -- No --> R["return previous"]
    Q -- Yes --> A["next = current.next"]
    A --> B["current.next = previous"]
    B --> C["previous = current"]
    C --> D["current = next"]
    D --> Q
```

---

## Approach 2: Recursive
Trust the function to reverse a smaller list, then fix up one link.

1. **Base case:** if `head == null` or `head.next == null`, the list is empty or a single node — return `head` as is.
2. **Recursive call:** `newHead = reverseList(head.next)` reverses everything **after** `head`. `newHead` is the last original node (the final answer).
3. **Fix the link:** `head.next` is still pointing at the node right after `head` (call it `second`), which is now the **tail** of the reversed sublist. Make it point back: `head.next.next = head`.
4. **Break the old link:** `head.next = null` so no cycle is created.
5. Return `newHead`.

```mermaid
sequenceDiagram
    participant R1 as reverse(1)
    participant R2 as reverse(2)
    participant R3 as reverse(3)
    R1->>R2: reverse(head.next)
    R2->>R3: reverse(head.next)
    R3-->>R2: base case, returns 3
    Note over R2: 2.next.next = 2 (3 to 2), 2.next = null
    R2-->>R1: returns 3
    Note over R1: 1.next.next = 1 (2 to 1), 1.next = null
    R1-->>R1: returns 3
```

The returned head (`3`) is passed unchanged all the way back up the call stack.

---

## Worked Examples
**Iterative**, list `1 → 2 → 3`:

| Iteration | previous | current | next | Action | Reversed so far |
|---|---|---|---|---|---|
| start | null | 1 | — | — | — |
| 1 | null → 1 | 1 → 2 | 2 | `1.next = null` | `1 → null` |
| 2 | 1 → 2 | 2 → 3 | 3 | `2.next = 1` | `2 → 1 → null` |
| 3 | 2 → 3 | 3 → null | null | `3.next = 2` | `3 → 2 → 1 → null` |
| end | 3 | null | — | loop stops | return `3` |

**Recursive**, list `1 → 2 → 3`:

| Call | head | Action |
|---|---|---|
| `reverse(1)` | 1 | calls `reverse(2)` |
| `reverse(2)` | 2 | calls `reverse(3)` |
| `reverse(3)` | 3 | `head.next == null` → returns `3` |
| back in `reverse(2)` | 2 | `2.next.next = 2` (3 → 2), `2.next = null`, returns `3` |
| back in `reverse(1)` | 1 | `1.next.next = 1` (2 → 1), `1.next = null`, returns `3` |

Result: `3 → 2 → 1`.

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

### Approach 1 – Iterative
```java
public static ListNode reverseListIterative(ListNode head) {
    ListNode current = head;
    ListNode previous = null;

    while (current != null) {
        ListNode next = current.next;
        current.next = previous;
        previous = current;
        current = next;
    }
    return previous;
}
```

### Approach 2 – Recursive
```java
public static ListNode reverseListRecursive(ListNode head) {
    if (head == null || head.next == null) {
        return head;
    }

    ListNode newHead = reverseListRecursive(head.next);
    head.next.next = head;
    head.next = null;
    return newHead;
}
```

Run:
```bash
javac ReverseLinkedList.java
java ReverseLinkedList
```
Expected output:
```
3 2 1
2 1
1
(empty)
```

---

## Complexity
Let `n` = number of nodes.

| | Iterative | Recursive |
|---|---|---|
| Time | **O(n)** — each node is visited once | **O(n)** — one call per node |
| Space | **O(1)** — only three pointers | **O(n)** — the recursion call stack grows to depth `n` |

---

## Tips & Tricks
- Always save `current.next` **before** overwriting it — otherwise the remainder of the list is lost.
- In the iterative version, the answer is `previous` (not `current`), because `current` ends up `null`.
- In the recursive version, the returned head never changes; only the links are fixed on the way back up.
- Don't forget `head.next = null` in the recursive version, or the last two nodes form a cycle.
- Prefer the iterative version in production: O(1) space and no risk of stack overflow on long lists.

---

## Practice Problems
- LeetCode 92 – Reverse Linked List II
- LeetCode 25 – Reverse Nodes in k-Group
- LeetCode 234 – Palindrome Linked List
- LeetCode 143 – Reorder List

---

## Common Mistakes to Avoid
- Overwriting `current.next` without saving it first.
- Returning `current` instead of `previous` in the iterative version.
- Forgetting `head.next = null` in the recursive version, creating a cycle.
- Missing the base case for an empty list (`head == null`) in the recursive version.

---

## Summary
- Reversing a linked list means flipping each node's `next` pointer to its predecessor.
- **Iterative:** three pointers (`previous`, `current`, `next`), O(n) time, O(1) space.
- **Recursive:** reverse the rest, then set `head.next.next = head` and `head.next = null`; O(n) time, O(n) stack space.

