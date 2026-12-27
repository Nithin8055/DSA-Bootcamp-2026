# LeetCode 83 – Remove Duplicates from Sorted List

**Video Link:** https://www.youtube.com/watch?v=0ZhewylUTyE
**Video Title:** LeetCode 83 | Remove Duplicates from Sorted List

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Sorted Means Duplicates Are Adjacent](#core-concept-sorted-means-duplicates-are-adjacent)
4. [Approach: Single Pointer Traversal](#approach-single-pointer-traversal)
5. [Worked Example](#worked-example)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Remove_Duplicates_from_Sorted_List_Complete_Guide.md` – this guide
- `RemoveDuplicatesFromSortedList.java` – runnable solution with `main`
- `RemoveDuplicatesSinglePointer.java` – standalone single-pointer approach

---

## Introduction
Removing duplicates from an **unsorted** list normally needs extra memory (like a `HashSet`). But when the list is **sorted**, equal values are always **next to each other**, so a single pass with one pointer is enough — no extra space needed.

---

## Problem Statement
Given the `head` of a **sorted** linked list, delete all duplicates such that each element appears **only once**. Return the linked list **sorted** as well.

| Input | Output |
|---|---|
| `1 → 1 → 2` | `1 → 2` |
| `1 → 1 → 2 → 3 → 3` | `1 → 2 → 3` |

```mermaid
graph LR
    A1["1"] --> A2["1"] --> A3["2"] --> A4["3"] --> A5["3"] --> A6["null"]
```

---

## Core Concept: Sorted Means Duplicates Are Adjacent
Because the list is guaranteed to be in ascending order, any duplicate of a value must sit **immediately after** it. So we never need to look further than `current.next`:

- If `current.val == current.next.val`, the next node is a duplicate → **skip it** by pointing `current.next` to `current.next.next`.
- Otherwise, move `current` forward normally.

```mermaid
flowchart TD
    A["current"] --> Q{"current.val == current.next.val?"}
    Q -- Yes --> S["current.next = current.next.next (skip duplicate, stay on current)"]
    Q -- No --> M["current = current.next"]
```

---

## Approach: Single Pointer Traversal
1. Create a pointer `current = head`.
2. Loop **while** `current != null && current.next != null`:
   - If `current.val == current.next.val`: unlink the duplicate with `current.next = current.next.next`. Do **not** advance `current` — the new next node might also be a duplicate.
   - Else: advance `current = current.next`.
3. Return `head` (the head itself never changes, since the first occurrence of each value is always kept).

The loop condition checks `current != null` first to avoid a `NullPointerException`, then `current.next != null` because the comparison reads `current.next.val`.

---

## Worked Example
List: `1 → 1 → 2 → 3 → 3`

| Step | current | current.next | Equal? | Action | List state |
|---|---|---|---|---|---|
| 1 | 1 | 1 | yes | `current.next = current.next.next` | `1 → 2 → 3 → 3` |
| 2 | 1 | 2 | no | `current = current.next` | `1 → 2 → 3 → 3` |
| 3 | 2 | 3 | no | `current = current.next` | `1 → 2 → 3 → 3` |
| 4 | 3 | 3 | yes | `current.next = current.next.next` (null) | `1 → 2 → 3` |
| 5 | 3 | null | loop ends | — | `1 → 2 → 3` |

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

### Single Pointer Approach
```java
public static ListNode deleteDuplicates(ListNode head) {
    ListNode current = head;

    while (current != null && current.next != null) {
        if (current.val == current.next.val) {
            current.next = current.next.next;
        } else {
            current = current.next;
        }
    }
    return head;
}
```

Run:
```bash
javac RemoveDuplicatesFromSortedList.java
java RemoveDuplicatesFromSortedList
```
Expected output:
```
1 2
1 2 3
```

---

## Complexity
Let `n` = number of nodes.

| | Single Pointer |
|---|---|
| Time | **O(n)** — each node is visited at most once |
| Space | **O(1)** — only one extra pointer |

---

## Tips & Tricks
- The sorted guarantee is the key: it turns "find duplicates anywhere" into "compare with the next node".
- Do **not** advance `current` after removing a duplicate — a run like `1 → 1 → 1` needs several skips.
- Check `current != null` before `current.next != null` to avoid a `NullPointerException`.
- This also handles an empty list (`head == null`): the loop never runs and `null` is returned.

---

## Practice Problems
- LeetCode 82 – Remove Duplicates from Sorted List II
- LeetCode 26 – Remove Duplicates from Sorted Array
- LeetCode 203 – Remove Linked List Elements
- LeetCode 19 – Remove Nth Node From End of List

---

## Common Mistakes to Avoid
- Moving `current` forward right after unlinking a duplicate, which skips checks for runs of 3+ equal values.
- Accessing `current.next.val` without confirming `current.next != null`.
- Using a `HashSet` — it works but wastes O(n) space when the sorted property makes it unnecessary.
- Returning `current` instead of `head`.

---

## Summary
- In a sorted linked list, duplicates are adjacent.
- Walk with one pointer; if `current.val == current.next.val`, skip the next node; otherwise advance.
- Time: **O(n)**, Space: **O(1)**.

