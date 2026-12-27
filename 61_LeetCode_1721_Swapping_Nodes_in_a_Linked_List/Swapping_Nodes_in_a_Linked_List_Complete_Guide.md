# LeetCode 1721 – Swapping Nodes in a Linked List

**Video Link:** https://www.youtube.com/watch?v=6dlUBAmY11g
**Video Title:** LeetCode 1721 : Swapping Nodes in a Linked List

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Find Both Nodes in One Pass](#core-concept-find-both-nodes-in-one-pass)
4. [Approach: Reference Pointers a and b](#approach-reference-pointers-a-and-b)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Swapping_Nodes_in_a_Linked_List_Complete_Guide.md` – this guide
- `SwappingNodesInLinkedList.java` – runnable solution with `main`
- `SwapKthNodesValues.java` – standalone one-pass approach

---

## Introduction
Unlike Swap Nodes in Pairs (LeetCode 24), this problem only asks for the **values** of two nodes to be swapped. The links between nodes are **never touched**, which makes it much easier: find the two nodes, then swap their values the same way two integer variables are swapped with a temporary variable.

The only real work is locating the **k-th node from the start** and the **k-th node from the end** efficiently, and the technique for that was used earlier in Remove Nth Node From End of List (LeetCode 19).

---

## Problem Statement
You are given the `head` of a linked list and an integer `k`. Return the head of the linked list after swapping the **values** of the `k`-th node from the beginning and the `k`-th node from the end (the list is **1-indexed**).

| head | k | Output |
|---|---|---|
| `1 → 2 → 3 → 4 → 5` | 2 | `1 → 4 → 3 → 2 → 5` |
| `1` | 1 | `1` |
| `1 → 2` | 1 | `2 → 1` |
| `1 → 2 → 3` | 2 | `1 → 2 → 3` (both positions are the same middle node) |

```mermaid
graph LR
    subgraph "Before (k = 2)"
    A1["1"] --> A2["2 (2nd from start)"] --> A3["3"] --> A4["4 (2nd from end)"] --> A5["5"]
    end
```

```mermaid
graph LR
    subgraph "After (values swapped)"
    B1["1"] --> B2["4"] --> B3["3"] --> B4["2"] --> B5["5"]
    end
```

---

## Core Concept: Find Both Nodes in One Pass
1. **k-th node from the start:** move a pointer `current` forward `k - 1` times from `head`. Save this node as `a`.
2. **k-th node from the end:** this is the same "gap" technique as in LeetCode 19. Let `b` start at `head`. Now keep moving `current` to the end of the list while moving `b` along with it. At that moment `current` has already moved `k - 1` steps, so it is exactly `k - 1` nodes ahead of `b`. When `current` reaches the **last node**, `b` is exactly `k - 1` nodes before the last node, which is the **k-th node from the end**.
3. **Swap values:** `temp = a.val; a.val = b.val; b.val = temp`.

```mermaid
flowchart TD
    S["current = head"] --> F["move current k-1 steps; a = current"]
    F --> B["b = head"]
    B --> Q{"current.next != null?"}
    Q -- Yes --> M["current = current.next; b = b.next"]
    M --> Q
    Q -- No --> W["swap a.val and b.val"]
    W --> R["return head"]
```

The key point is that `current` is **reused** for both jobs. After the first loop it sits on node `a`, and the second loop continues from there, so the list is walked only **once** overall.

---

## Approach: Reference Pointers a and b
1. Set `current = head`.
2. Loop `i` from `1` to `k - 1` (strictly **less than** `k`): `current = current.next`. Now `current` is the k-th node from the start.
3. Set `a = current` (a saved reference to that node) and `b = head`.
4. While `current.next != null`: advance both `current = current.next` and `b = b.next`.
5. `b` is now the k-th node from the end. Swap `a.val` and `b.val` using a temporary variable.
6. Return `head`.

The loop in step 2 runs `k - 1` times: for `k = 1` it does not run at all, so `current` stays on the head, which is correct (the 1st node from the start).

---

## Worked Examples
List `1 → 2 → 3 → 4 → 5`, `k = 2`:

**Step 1 – move `current` to the k-th node (`k - 1 = 1` step):**

| | current |
|---|---|
| start | 1 |
| after 1 step | 2 |

Save `a = 2` and set `b = 1` (head).

**Step 2 – move `current` and `b` together until `current.next == null`:**

| Iteration | current | b | `current.next` null? |
|---|---|---|---|
| 1 | 3 | 2 | no |
| 2 | 4 | 3 | no |
| 3 | 5 | 4 | **yes** (stop) |

`a = 2` (2nd from the start) and `b = 4` (2nd from the end). Swap their values.

Result: `1 → 4 → 3 → 2 → 5`.

List `1 → 2 → 3`, `k = 2`: `a = 2` (the middle node). `current` moves to `3`, `b` moves to `2`, so `b` is the same node as `a`. Swapping a node's value with itself changes nothing.

Result: `1 → 2 → 3`.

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

### One-Pass Approach
```java
public static ListNode swapNodes(ListNode head, int k) {
    ListNode current = head;
    for (int i = 1; i < k; i++) {
        current = current.next;
    }

    ListNode a = current; // k-th node from the start
    ListNode b = head;    // will become the k-th node from the end

    while (current.next != null) {
        current = current.next;
        b = b.next;
    }

    int temp = a.val;
    a.val = b.val;
    b.val = temp;

    return head;
}
```

Run:
```bash
javac SwappingNodesInLinkedList.java
java SwappingNodesInLinkedList
```
Expected output:
```
1 4 3 2 5
7 9 6 6 8 7 3 0 9 5
1
2 1
1 2 3
5 2 3 4 1
```

---

## Complexity
Let `n` = number of nodes.

| | One-Pass Approach |
|---|---|
| Time | **O(n)** — a single traversal of the list |
| Space | **O(1)** — a few pointers and one temporary `int` |

---

## Tips & Tricks
- Only the **values** are swapped, so no links need to be reconnected and the head never changes.
- The first loop must run **while `i < k`** starting from `i = 1`, so that it takes `k - 1` steps. Using `i <= k` lands one node too far.
- Reusing `current` for the second traversal is what keeps the solution to a single pass.
- If both positions refer to the same node (the exact middle of an odd-length list), the swap is harmless.

---

## Practice Problems
- LeetCode 19 – Remove Nth Node From End of List
- LeetCode 876 – Middle of the Linked List
- LeetCode 24 – Swap Nodes in Pairs
- LeetCode 92 – Reverse Linked List II

---

## Common Mistakes to Avoid
- Moving `current` `k` steps instead of `k - 1`, which selects the wrong node.
- Looping `while (current != null)` in the second loop, which runs `b` one node too far; the condition must be `current.next != null`.
- Forgetting to save `a` before reusing `current` for the second traversal.
- Overcomplicating the problem by relinking nodes when only the values need to be swapped.

---

## Summary
- Swap the **values** of the k-th node from the start and the k-th node from the end.
- Walk `current` forward `k - 1` steps and save it as `a`; then start `b` at `head` and advance `current` and `b` together until `current` reaches the last node, so `b` becomes the k-th node from the end.
- Swap `a.val` and `b.val` with a temporary variable and return `head`.
- Time: **O(n)**, Space: **O(1)**.

