# LeetCode 2095 – Delete the Middle Node of a Linked List

**Video Link:** https://www.youtube.com/watch?v=AKIXr5yIzKY
**Video Title:** LeetCode 2095: Deleting the Middle Node of a Linked List | Efficient Coding Guide

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Slow/Fast Pointers With a Trailing Pointer](#core-concept-slowfast-pointers-with-a-trailing-pointer)
4. [Approach: One Pass](#approach-one-pass)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Delete_Middle_Node_Complete_Guide.md` – this guide
- `DeleteMiddleNode.java` – runnable solution with `main`
- `DeleteMiddleNodeSlowFast.java` – standalone slow/fast pointer approach

---

## Introduction
This problem combines two techniques already seen in earlier modules:

- **Find the middle** of a linked list with slow and fast pointers (LeetCode 876).
- **Delete a node** by relinking the node **before** it (as in LeetCode 19).

To delete a node in a singly linked list you must reach the node **just before** it. So alongside the usual `slow` and `fast` pointers we keep a third pointer that trails one step behind `slow`.

---

## Problem Statement
Given the `head` of a linked list, delete the **middle node** and return the head of the modified list.

The middle node of a list of size `n` is the node at 0-based index `⌊n / 2⌋`. For an even-length list, that is the **second** of the two middle nodes.

| Input | Middle node | Output |
|---|---|---|
| `1 → 3 → 4 → 7 → 1 → 2 → 6` | `7` (index 3) | `1 → 3 → 4 → 1 → 2 → 6` |
| `1 → 2 → 3 → 4` | `3` (index 2) | `1 → 2 → 4` |
| `2 → 1` | `1` (index 1) | `2` |
| `1` | `1` (only node) | `[]` (empty) |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3 (middle)"] --> A4["4"] --> A5["5"]
    end
```

```mermaid
graph LR
    subgraph After
    B1["1"] --> B2["2"] --> B4["4"] --> B5["5"]
    end
```

---

## Core Concept: Slow/Fast Pointers With a Trailing Pointer
Use three pointers:

- `slow` – moves **one** step at a time.
- `fast` – moves **two** steps at a time.
- `current` – stays **one step behind** `slow` (it is set to `slow` just before `slow` moves).

When `fast` reaches the end of the list, `slow` is on the middle node and `current` is on the node **right before** it. Deleting the middle then needs just one line:

`current.next = slow.next`

```mermaid
flowchart TD
    S["slow = head, fast = head"] --> Q{"fast != null AND fast.next != null?"}
    Q -- Yes --> M["current = slow; slow = slow.next; fast = fast.next.next"]
    M --> Q
    Q -- No --> D["current.next = slow.next"]
    D --> R["return head"]
```

The loop condition checks `fast != null` first, then `fast.next != null`, so `fast.next.next` is never evaluated on a `null` reference.

---

## Approach: One Pass
1. **Early exit:** if `head == null` or `head.next == null`, the list is empty or has a single node. Deleting its middle leaves nothing → return `null`.
2. Set `slow = head`, `fast = head`, `current = null`.
3. Loop **while** `fast != null && fast.next != null`:
   - `current = slow`
   - `slow = slow.next`
   - `fast = fast.next.next`
4. `slow` is now the middle node and `current` is the node before it. Delete with `current.next = slow.next`.
5. Return `head`.

Because the list has at least two nodes at this point, the loop runs at least once, so `current` is never `null` when it is used. The head can never be the node being deleted here (the middle of a list with two or more nodes has index ≥ 1).

---

## Worked Examples
List `1 → 2 → 3 → 4 → 5` (5 nodes, middle is `3`):

| Step | current | slow | fast | Loop condition |
|---|---|---|---|---|
| start | null | 1 | 1 | `fast` and `fast.next` exist |
| 1 | 1 | 2 | 3 | `fast` and `fast.next` exist |
| 2 | 2 | 3 | 5 | `fast.next` is null → stop |

`slow = 3` is the middle, `current = 2`. Set `2.next = 3.next` (which is `4`).

Result: `1 → 2 → 4 → 5`.

List `1 → 2 → 3 → 4` (4 nodes, middle is the second middle, `3`):

| Step | current | slow | fast | Loop condition |
|---|---|---|---|---|
| start | null | 1 | 1 | continue |
| 1 | 1 | 2 | 3 | continue |
| 2 | 2 | 3 | null | `fast` is null → stop |

Set `2.next = 3.next` (which is `4`).

Result: `1 → 2 → 4`.

List `2 → 1` (2 nodes):

| Step | current | slow | fast | Loop condition |
|---|---|---|---|---|
| start | null | 2 | 2 | continue |
| 1 | 2 | 1 | null | `fast` is null → stop |

Set `2.next = 1.next` (which is `null`).

Result: `2`.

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

### Slow/Fast Pointer Approach
```java
public static ListNode deleteMiddle(ListNode head) {
    if (head == null || head.next == null) {
        return null;
    }

    ListNode slow = head;
    ListNode fast = head;
    ListNode current = null;

    while (fast != null && fast.next != null) {
        current = slow;
        slow = slow.next;
        fast = fast.next.next;
    }

    current.next = slow.next;
    return head;
}
```

Run:
```bash
javac DeleteMiddleNode.java
java DeleteMiddleNode
```
Expected output:
```
1 3 4 1 2 6
1 2 4
2
(empty)
1 2 4 5
```

---

## Complexity
Let `n` = number of nodes.

| | Slow/Fast Pointer Approach |
|---|---|
| Time | **O(n)** — a single pass; `fast` covers the list in about `n / 2` iterations |
| Space | **O(1)** — only three pointers |

---

## Tips & Tricks
- To delete a node in a singly linked list you must hold the node **before** it; a trailing pointer gives you that for free during the same traversal.
- Update `current = slow` **before** moving `slow`, so `current` always trails by exactly one node.
- The loop condition and the pointer speeds are the same as in Middle of the Linked List (LeetCode 876), so the middle is the same node (the second middle for even lengths).
- The single-node case is the only one where the head itself is deleted, so handle it up front.

---

## Practice Problems
- LeetCode 876 – Middle of the Linked List
- LeetCode 19 – Remove Nth Node From End of List
- LeetCode 141 – Linked List Cycle
- LeetCode 234 – Palindrome Linked List

---

## Common Mistakes to Avoid
- Forgetting the single-node (or empty) case, which causes a `NullPointerException` on `current.next`.
- Updating `current` **after** moving `slow`, so it points at the middle node instead of the one before it.
- Checking `fast.next != null` before `fast != null`, which throws a `NullPointerException` when `fast` is already `null`.
- Returning `slow` or `current` instead of `head`.

---

## Summary
- Find the middle with slow/fast pointers, keeping a third pointer one step behind `slow`.
- When the loop ends, `current.next = slow.next` removes the middle node.
- Handle the empty and single-node cases up front by returning `null`.
- Time: **O(n)**, Space: **O(1)**.

