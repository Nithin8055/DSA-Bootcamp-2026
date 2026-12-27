# LeetCode 19 – Remove Nth Node From End of List

**Video Link:** https://www.youtube.com/watch?v=YLqD2khkmCc
**Video Title:** Remove nth node from end of list ( LeetCode 19 Java )

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Why a Naive Two-Pass Solution Is Risky](#why-a-naive-two-pass-solution-is-risky)
4. [Core Concept: Gap of N Using Two Pointers](#core-concept-gap-of-n-using-two-pointers)
5. [Approach: One-Pass Fast/Slow Pointer](#approach-one-pass-fastslow-pointer)
6. [Edge Case: Removing the Head Node](#edge-case-removing-the-head-node)
7. [Worked Example](#worked-example)
8. [Code](#code)
9. [Complexity](#complexity)
10. [Tips & Tricks](#tips--tricks)
11. [Practice Problems](#practice-problems)
12. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
13. [Summary](#summary)

**Files in this module**
- `Remove_Nth_Node_From_End_Complete_Guide.md` – this guide
- `RemoveNthFromEnd.java` – runnable solution with `main`
- `RemoveNthFromEndOnePass.java` – standalone one-pass fast/slow pointer approach

---

## Introduction
Deleting the **nth node from the end** of a singly linked list is tricky because a linked list only exposes a `next` pointer — there's no way to look backward or know the total length without first measuring it. The elegant one-pass solution reuses the familiar **fast/slow pointer** idea, but this time with the fast pointer given a **head start** of `n` steps.

---

## Problem Statement
Given the `head` of a linked list, remove the `n`th node **from the end** of the list, and return its head.

- `n` counts from the end: `n = 1` means the last node, `n = 2` means the second-to-last node, etc.
- It is guaranteed that `n` is valid (`1 ≤ n ≤ length of the list`).

| List | n | Removed node | Result |
|---|---|---|---|
| `1 → 2 → 3 → 4 → 5` | 2 | `4` (2nd from end) | `1 → 2 → 3 → 5` |
| `1` | 1 | `1` (only node) | `[]` (empty list) |
| `1 → 2` | 2 | `1` (head itself) | `2` |

```mermaid
graph LR
    A1["1"] --> A2["2"] --> A3["3"] --> A4["4 (remove, n=2 from end)"] --> A5["5"]
```

---

## Why a Naive Two-Pass Solution Is Risky
The straightforward idea:
1. **Pass 1:** walk the whole list to count its `length`.
2. **Pass 2:** walk again to the `(length - n)`th node and unlink the next one.

This works, but it requires visiting the list **twice**. In a real-world scenario — for example, a growing log file being read line-by-line — the list could be **modified between the two passes** (a new line appended after the length was counted). That would make the second pass operate on stale information and delete the wrong node. An interviewer will typically ask for a solution that works correctly in a **single pass**.

---

## Core Concept: Gap of N Using Two Pointers
Use two pointers, both starting at `head`, but first move the **fast** pointer `n` steps **ahead alone**:

1. Advance `fast` by `n` steps.
2. Now move `slow` and `fast` **together**, one step at a time, until `fast` reaches the **last node** (`fast.next == null`).
3. Because the pointers always stay exactly `n` nodes apart, when `fast` is at the last node, `slow` is sitting exactly at the node **just before** the one to delete.
4. Unlink: `slow.next = slow.next.next`.

```mermaid
flowchart TD
    S["slow = head, fast = head"] --> A["advance fast by n steps"]
    A --> Q{"fast.next == null?"}
    Q -- Yes --> R0["fast is already the last node: slow stayed at head -> head itself must be removed"]
    Q -- No --> L["move slow and fast together, 1 step each"]
    L --> Q2{"fast.next == null?"}
    Q2 -- No --> L
    Q2 -- Yes --> D["slow.next = slow.next.next"]
    D --> T["return head"]
```

---

## Approach: One-Pass Fast/Slow Pointer
1. Move `fast` forward `n` times (`fast = fast.next`, repeated `n` times).
2. **Special case:** if `fast` is now `null`, it means the node to delete is the **head itself** (the list has exactly `n` nodes) — simply return `head.next`.
3. Otherwise, loop **while** `fast.next != null`: advance both `slow = slow.next` and `fast = fast.next`.
4. When the loop ends, `fast` is at the last node and `slow` is at the node right before the target → perform `slow.next = slow.next.next`.
5. Return the (possibly unchanged) `head`.

---

## Edge Case: Removing the Head Node
If `n` equals the total length of the list, the node to remove is the **head** itself. After advancing `fast` by `n` steps, `fast` falls off the end (`fast == null`) **before** the "move together" loop even starts. This is detected immediately, and the fix is simply to return `head.next` — no unlinking needed, since the head node is dropped by just returning the next node as the new head.

```mermaid
graph LR
    H1["1 (head)"] --> H2["2"]
    note1["n = 2: fast steps off the end after 2 hops -> remove head -> return head.next (2)"]
```

---

## Worked Example
List: `1 → 2 → 3 → 4 → 5`, `n = 2` (remove the 2nd node from the end, which is `4`).

**Step 1 – advance fast by n = 2 steps:**

| | slow | fast |
|---|---|---|
| start | 1 | 1 |
| after advancing fast | 1 | 3 |

`fast` (`3`) is not `null`, so we don't hit the head-removal special case.

**Step 2 – move both together until `fast.next == null`:**

| Step | slow | fast | fast.next == null? |
|---|---|---|---|
| 1 | 2 | 4 | no |
| 2 | 3 | 5 | **yes** → stop |

**Step 3 – unlink:** `slow` is `3`, `slow.next` is `4`, `slow.next.next` is `5`. Set `slow.next = 5`.

Result: `1 → 2 → 3 → 5` ✅ (node `4` removed).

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

### One-Pass Fast/Slow Pointer Approach
```java
public static ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode slow = head;
    ListNode fast = head;

    for (int i = 0; i < n; i++) {
        fast = fast.next;
    }

    if (fast == null) {
        // The node to remove is the head itself.
        return head.next;
    }

    while (fast.next != null) {
        slow = slow.next;
        fast = fast.next;
    }

    slow.next = slow.next.next;
    return head;
}
```

Run:
```bash
javac RemoveNthFromEnd.java
java RemoveNthFromEnd
```
Expected output:
```
1 2 3 5
(empty)
2
```

---

## Complexity
Let `n` = number of nodes in the list (renaming to avoid clashing with the parameter name used in the problem — here `len` = list length).

| | One-Pass Fast/Slow Pointer |
|---|---|
| Time | **O(len)** — fast pointer travels the whole list once; slow trails behind |
| Space | **O(1)** — only two pointer variables |

Compared to the naive two-pass approach (also O(len) time, O(1) space), the one-pass version is **safer** against concurrent modifications and is the preferred interview-ready answer, even though both share the same asymptotic complexity.

---

## Tips & Tricks
- Giving `fast` a **head start of `n` steps** is what creates the fixed gap needed to locate the node just before the target in a single traversal.
- Always check whether `fast` becomes `null` right after the head-start loop — that signals the head node itself must be removed.
- The loop condition is `fast.next != null` (not `fast != null`) because we want to stop with `slow` pointing to the node **before** the one to delete, not at the last node itself.
- Using a **dummy node** before `head` (`dummy.next = head`) is a common alternative that unifies the head-removal case with the general case, avoiding the separate `if (fast == null)` branch — worth knowing as a variant.

---

## Practice Problems
- LeetCode 876 – Middle of the Linked List
- LeetCode 141 – Linked List Cycle
- LeetCode 2095 – Delete the Middle Node of a Linked List
- LeetCode 83 – Remove Duplicates from Sorted List

---

## Common Mistakes to Avoid
- Forgetting the special case where `n` equals the list length (removing the head) — this causes a `NullPointerException` if not handled before the main loop.
- Using `fast != null` instead of `fast.next != null` as the loop condition, which leaves `slow` at the wrong node (one position too far).
- Relying on a two-pass (count-then-delete) approach in an interview without acknowledging the one-pass alternative and why it's preferred.
- Forgetting to return `head.next` (not `head`) in the head-removal special case.

---

## Summary
- Removing the nth node from the end is solved in **one pass** by giving the fast pointer an `n`-step head start, then moving both pointers together.
- When `fast` reaches the last node, `slow` is exactly at the node before the target — unlink with `slow.next = slow.next.next`.
- If `fast` falls off the list right after the head start, the head itself must be removed — return `head.next`.
- Time: **O(len)**, Space: **O(1)**.

