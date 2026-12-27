# LeetCode 876 – Middle of the Linked List

**Video Link:** https://www.youtube.com/watch?v=cmrXylPxQzc
**Video Title:** Middle of the Linked List (#leetcode 876 Java)

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Slow and Fast Pointers](#core-concept-slow-and-fast-pointers)
4. [Approach: Two-Pointer Traversal](#approach-two-pointer-traversal)
5. [Worked Example (Odd Length)](#worked-example-odd-length)
6. [Worked Example (Even Length)](#worked-example-even-length)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Middle_of_the_Linked_List_Complete_Guide.md` – this guide
- `MiddleOfLinkedList.java` – runnable solution with `main`
- `MiddleOfLinkedListTwoPointer.java` – standalone slow/fast pointer approach

---

## Introduction
Finding the **middle node** of a linked list is a classic two-pointer problem. A linked list doesn't support random access (no `list[i]` like an array), so we can't jump straight to index `n/2`. Instead, we use the **slow and fast pointer** technique — the same trick used in cycle detection (LeetCode 141) — to reach the middle in a **single pass**, without first counting the total length.

---

## Problem Statement
Given the `head` of a singly linked list, return the **middle node** of the linked list.

If there are **two** middle nodes (i.e., the list has an **even** number of nodes), return **the second middle node**.

| List | Number of nodes | Middle | Output |
|---|---|---|---|
| `1 → 2 → 3 → 4 → 5` | 5 (odd) | node `3` | `[3,4,5]` |
| `1 → 2 → 3 → 4 → 5 → 6` | 6 (even) | nodes `3` and `4` → return the **second** | `[4,5,6]` |

```mermaid
graph LR
    A1["1"] --> A2["2"] --> A3["3 (middle)"] --> A4["4"] --> A5["5"]
```

```mermaid
graph LR
    B1["1"] --> B2["2"] --> B3["3"] --> B4["4 (middle, second of two)"] --> B5["5"] --> B6["6"]
```

---

## Core Concept: Slow and Fast Pointers
Use two pointers starting at `head`:

- **Slow pointer**: moves **one** step at a time (`slow = slow.next`).
- **Fast pointer**: moves **two** steps at a time (`fast = fast.next.next`).

Since `fast` always travels twice as far as `slow` in the same number of iterations, the moment `fast` reaches the **end** of the list, `slow` is sitting exactly at the **middle**.

```mermaid
flowchart TD
    S["slow = head, fast = head"] --> Q{"fast != null AND fast.next != null?"}
    Q -- Yes --> M["slow = slow.next; fast = fast.next.next"]
    M --> Q
    Q -- No --> R["return slow (middle node)"]
```

---

## Approach: Two-Pointer Traversal
1. Initialize `slow = head` and `fast = head`.
2. Loop **while** `fast != null && fast.next != null`:
   - Advance `slow = slow.next` (one step).
   - Advance `fast = fast.next.next` (two steps).
3. When the loop ends (because `fast` or `fast.next` became `null`), `slow` is at the middle — return it.

The loop condition must check `fast.next != null` **before** doing `fast.next.next`, otherwise calling `.next` on a `null` reference throws a `NullPointerException`. Checking `fast != null` first short-circuits safely when `fast` is already `null`.

This single condition naturally handles **both** parities:
- **Odd length**: `fast` becomes exactly `null` when it reaches one past the last node → loop stops → `slow` is at the true single middle.
- **Even length**: `fast` reaches the last node, so `fast.next` is `null` → loop stops → `slow` has already advanced to the **second** of the two middle nodes, matching the problem's requirement.

---

## Worked Example (Odd Length)
List: `1 → 2 → 3 → 4 → 5` (5 nodes).

| Step | slow | fast | fast != null && fast.next != null? |
|---|---|---|---|
| start | 1 | 1 | yes |
| 1 | 2 | 3 | yes |
| 2 | 3 | 5 | **no** (`fast.next` is `null`) → stop |

Loop ends with `slow = 3` → **return node `3`** (`[3, 4, 5]`).

---

## Worked Example (Even Length)
List: `1 → 2 → 3 → 4 → 5 → 6` (6 nodes).

| Step | slow | fast | fast != null && fast.next != null? |
|---|---|---|---|
| start | 1 | 1 | yes |
| 1 | 2 | 3 | yes |
| 2 | 3 | 5 | yes |
| 3 | 4 | fast = 5.next.next = null | **no** (`fast` is `null`) → stop |

Loop ends with `slow = 4` → **return node `4`** (`[4, 5, 6]`) — correctly the **second** of the two middles (`3` and `4`).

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

### Slow and Fast Pointer Approach
```java
public static ListNode middleNode(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

Run:
```bash
javac MiddleOfLinkedList.java
java MiddleOfLinkedList
```
Expected output:
```
3 4 5
4 5 6
1
```

---

## Complexity
Let `n` = number of nodes in the list.

| | Slow/Fast Pointer Approach |
|---|---|
| Time | **O(n)** — a single pass; `fast` covers the list in `n/2` iterations |
| Space | **O(1)** — only two pointer variables, no extra data structure |

A naive two-pass approach (count the length first, then walk `length / 2` steps) also achieves O(n) time and O(1) space, but requires traversing the list **twice**. The slow/fast approach solves it in **one pass**.

---

## Tips & Tricks
- Always check `fast != null` **before** `fast.next != null` in the loop condition — short-circuit evaluation (`&&`) prevents a `NullPointerException` when `fast` is already `null`.
- The *order* of operations inside the loop (`slow` first, then `fast`) doesn't change the result here, but keep it consistent for readability.
- This exact pointer pattern (same loop condition as LeetCode 141 Linked List Cycle) naturally returns the **second** middle for even-length lists — no special-casing needed.
- If the problem instead asked for the **first** middle node in an even-length list, you would stop the fast pointer one step earlier, e.g. using a dummy/previous-of-slow pointer or adjusting the loop condition to `fast.next != null && fast.next.next != null`.

---

## Practice Problems
- LeetCode 141 – Linked List Cycle
- LeetCode 142 – Linked List Cycle II
- LeetCode 234 – Palindrome Linked List (uses middle-finding as a sub-step)
- LeetCode 143 – Reorder List (also uses middle-finding as a sub-step)

---

## Common Mistakes to Avoid
- Checking `fast.next != null` before `fast != null` — wrong order causes a `NullPointerException`.
- Forgetting that a single node (`n = 1`) should immediately return that node — the loop simply never executes, which the condition already handles correctly.
- Assuming you must count the list length first — the two-pointer trick avoids that extra pass entirely.
- Returning `fast` instead of `slow` — `fast` ends up at or past the end of the list, not the middle.

---

## Summary
- The middle of a linked list can be found in **one pass** using a slow pointer (1 step) and a fast pointer (2 steps).
- When `fast` reaches the end (`null` or `fast.next == null`), `slow` is exactly at the middle.
- For an **even**-length list, this approach naturally lands on the **second** of the two middle nodes, as required by LeetCode 876.
- Time: **O(n)**, Space: **O(1)**.

