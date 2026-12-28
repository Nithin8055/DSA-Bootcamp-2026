# LeetCode 2181 – Merge Nodes in Between Zeros

**Video Link:** https://www.youtube.com/watch?v=4etfZyW29qM
**Video Title:** LeetCode 2181 : Merge Nodes in Between Zeros

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Constraints & Key Observations](#constraints--key-observations)
4. [Core Concept: Reuse the List In-Place](#core-concept-reuse-the-list-in-place)
5. [Approach: One Pass, Zero Extra Space](#approach-one-pass-zero-extra-space)
6. [Worked Examples](#worked-examples)
7. [Code](#code)
8. [Complexity](#complexity)
9. [Tips & Tricks](#tips--tricks)
10. [Practice Problems](#practice-problems)
11. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
12. [Summary](#summary)

**Files in this module**
- `Merge_Nodes_in_Between_Zeros_Complete_Guide.md` – this guide
- `MergeNodesInBetweenZeros.java` – runnable solution with `main`
- `MergeNodesOnePass.java` – standalone one-pass, in-place approach

```powershell
javac MergeNodesOnePass.java
java MergeNodesOnePass
```

---

## Introduction

LeetCode marks this problem as **Medium**, but once the pattern clicks, it behaves like an **Easy** one. You are given a singly linked list where groups of values sit **between pairs of zeros**. The task is to replace every group with a single node holding the **sum** of that group, and output the resulting (shorter) list.

---

## Problem Statement

You are given the `head` of a linked list, which contains `0`s used as **separators** between groups of non-zero numbers. The beginning and the end of the list are always `0`.

For each group of consecutive non-zero nodes, replace the group (and the leading `0` that encloses it) with **one node** whose value is the **sum** of that group. Remove the trailing zeros so only the merged sums remain. Return the head of the modified list.

| Input | Output |
|---|---|
| `0 → 3 → 1 → 0 → 4 → 5 → 2 → 0` | `4 → 11` |
| `0 → 1 → 0 → 3 → 0 → 2 → 2 → 0` | `1 → 3 → 4` |

```mermaid
graph LR
    subgraph "Input: 0 3 1 0 4 5 2 0"
    A0["0"] --> A1["3"] --> A2["1"] --> A3["0"] --> A4["4"] --> A5["5"] --> A6["2"] --> A7["0"]
    end
```

```mermaid
graph LR
    subgraph "Output: 4 11"
    B1["4 (3+1)"] --> B2["11 (4+5+2)"]
    end
```

---

## Constraints & Key Observations

- **"There are no two consecutive nodes with value 0"** — so every group has at least one non-zero value, and no list (or group) is ever empty.
- The **first** node is always `0` and the **last** node is always `0`.
- Because the list is only rebuilt by **merging in place**, no new `ListNode`s need to be allocated — the existing `0` nodes themselves can be reused to hold the group sums.

---

## Core Concept: Reuse the List In-Place

Since we are producing a **shorter** version of the same list, there is no need to build a brand-new list. Instead:

1. Keep a pointer `tail` that starts at `head` (the current write position — a node whose value will become a group sum).
2. Walk a second pointer `current` forward starting at `head.next` (the first value right after the leading `0`), accumulating a running `sum`.
3. Whenever `current` lands on a `0`, that marks the **end of a group**: write `sum` into `tail.val`, reset `sum` to `0`, and move `tail` forward to the node `current` is currently on (this zero node becomes the write target for the *next* group).
4. After the loop, cut the list short with `tail.next = null`, since everything after the last written sum is no longer needed.

```mermaid
flowchart TD
    A["tail = head, current = head.next, sum = 0"] --> B{"current != null?"}
    B -- No --> F["tail.next = null; return head"]
    B -- Yes --> C{"current.val == 0?"}
    C -- Yes --> D["tail.val = sum; sum = 0; tail = tail.next (if current.next != null)"]
    C -- No --> E["sum += current.val"]
    D --> G["current = current.next"]
    E --> G
    G --> B
```

The key insight: **`tail` always trails behind `current`, pointing at the most recent zero node**, which is recycled to store the sum for the group that just finished.

---

## Approach: One Pass, Zero Extra Space

1. `current = head.next` — skip the very first zero; there is nothing to sum yet.
2. `tail = head` — `head` itself is the first zero node and will be overwritten with the first group's sum.
3. `sum = 0`.
4. While `current != null`:
   - If `current.val == 0`: a group just ended.
     - `tail.val = sum` (write the completed sum into the reused zero node).
     - `sum = 0` (reset for the next group).
     - If `current.next != null`, move `tail = tail.next` so `tail` now sits on the zero node `current` is on — ready to be overwritten by the *next* group's sum.
   - Else: `sum += current.val` (still accumulating the current group).
   - `current = current.next`.
5. After the loop, `tail.next = null` — this chops off any leftover trailing zero node so the final list has exactly one node per group.
6. Return `head`.

### Why the `current.next != null` check before moving `tail`?

When `current` reaches the **very last** zero node (the list's terminator), we must **not** advance `tail` any further — `tail` should remain on the last written-sum node so that `tail.next = null` correctly truncates the list right after it.

---

## Worked Examples

### Example 1: `0 → 3 → 1 → 0 → 4 → 5 → 2 → 0`

| Step | current | current.val | sum | Action | tail |
|---|---|---|---|---|---|
| start | node 2 (`3`) | 3 | 0 | sum += 3 → 3 | node 1 (`0`) |
| next | node 3 (`1`) | 1 | 3 | sum += 1 → 4 | node 1 |
| next | node 4 (`0`) | 0 | 4 | tail.val = 4; sum = 0; tail → node 4 | node 4 |
| next | node 5 (`4`) | 4 | 0 | sum += 4 → 4 | node 4 |
| next | node 6 (`5`) | 5 | 4 | sum += 5 → 9 | node 4 |
| next | node 7 (`2`) | 2 | 9 | sum += 2 → 11 | node 4 |
| next | node 8 (`0`) | 0 | 11 | tail.val = 11; sum = 0; `current.next == null`, tail stays | node 4 |
| end | null | — | — | tail.next = null | node 4 |

Result: `4 → 11` ✅

### Example 2: `0 → 1 → 0 → 3 → 0 → 2 → 2 → 0`

| Group | Sum |
|---|---|
| `1` | 1 |
| `3` | 3 |
| `2 + 2` | 4 |

Result: `1 → 3 → 4` ✅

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

### One-Pass, In-Place Approach
```java
public static ListNode mergeNodes(ListNode head) {
    ListNode current = head.next; // skip the leading zero
    ListNode tail = head;         // where we write the next sum
    int sum = 0;

    while (current != null) {
        if (current.val == 0) {
            tail.val = sum;
            sum = 0;
            if (current.next != null) {
                tail = tail.next;
            }
        } else {
            sum += current.val;
        }
        current = current.next;
    }

    tail.next = null;
    return head;
}
```

Run:
```bash
javac MergeNodesOnePass.java
java MergeNodesOnePass
```
Expected output:
```
4 11
1 3 4
```

---

## Complexity

| | One-Pass In-Place Approach |
|---|---|
| Time | **O(n)** — a single traversal of the list |
| Space | **O(1)** — no new nodes are allocated; the existing zero nodes are reused to hold the sums |

---

## Tips & Tricks

- Think of each `0` node as a **"placeholder"** that already exists in the right position to become the next group's sum node — reuse it instead of allocating anything new.
- `tail` is always one step **behind** the group currently being summed; it only jumps forward once a group is fully summed.
- The guard `if (current.next != null)` before advancing `tail` prevents `tail` from running past the final sum node when the terminating zero is reached.
- Since no two zeros are ever adjacent, every group is guaranteed non-empty, so there's no need to special-case "empty sum" groups.

---

## Practice Problems

- LeetCode 206 – Reverse Linked List
- LeetCode 19 – Remove Nth Node From End of List
- LeetCode 82 – Remove Duplicates from Sorted List II
- LeetCode 203 – Remove Linked List Elements

---

## Common Mistakes to Avoid

- Starting `current` at `head` instead of `head.next`, which would treat the leading zero as part of the first group.
- Forgetting to reset `sum = 0` after writing it into `tail.val`, causing sums to bleed across groups.
- Moving `tail` forward unconditionally (without checking `current.next != null`), which can leave `tail` on a node that doesn't exist or break the final truncation.
- Allocating a brand-new list instead of reusing the existing zero nodes — unnecessary and uses extra space.
- Forgetting the final `tail.next = null`, leaving stray trailing zero nodes in the result.

---

## Summary

- Every group of non-zero values sits between two `0` separators; replace each group with a single node holding the group's sum.
- Reuse the list in place: `tail` recycles each zero node to store the sum of the group that just finished, while `current` scans ahead accumulating the running sum.
- When `current` lands on a zero, flush `sum` into `tail.val`, reset `sum`, and advance `tail` (only if more nodes remain).
- After the scan, `tail.next = null` trims the list down to exactly one node per group.
- Time: **O(n)**, Space: **O(1)**.

