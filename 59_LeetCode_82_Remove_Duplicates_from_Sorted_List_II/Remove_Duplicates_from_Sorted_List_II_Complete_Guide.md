# LeetCode 82 – Remove Duplicates from Sorted List II

**Video Link:** https://www.youtube.com/watch?v=yRlZ5cnqccQ
**Video Title:** LeetCode 82. Remove Duplicates from Sorted List II

---

## Table of Contents
1. [Introduction](#introduction)
2. [Problem Statement](#problem-statement)
3. [Core Concept: Skip the Whole Run of Duplicates](#core-concept-skip-the-whole-run-of-duplicates)
4. [Approach: Two Pointers (previous and current)](#approach-two-pointers-previous-and-current)
5. [Worked Examples](#worked-examples)
6. [Code](#code)
7. [Complexity](#complexity)
8. [Tips & Tricks](#tips--tricks)
9. [Practice Problems](#practice-problems)
10. [Common Mistakes to Avoid](#common-mistakes-to-avoid)
11. [Summary](#summary)

**Files in this module**
- `Remove_Duplicates_from_Sorted_List_II_Complete_Guide.md` – this guide
- `RemoveDuplicatesFromSortedListII.java` – runnable solution with `main`
- `RemoveAllDuplicatesPreviousCurrent.java` – standalone previous/current pointer approach

---

## Introduction
In **Remove Duplicates from Sorted List (LeetCode 83)** one copy of each value is kept. Here the rule is stricter: any value that appears **more than once** is removed **entirely**, so only values that occur exactly once survive.

Since the list is sorted, equal values sit next to each other. That makes it possible to detect and skip a whole run of duplicates in a single left-to-right pass.

---

## Problem Statement
Given the `head` of a **sorted** linked list, delete **all nodes that have duplicate numbers**, leaving only distinct numbers from the original list. Return the linked list **sorted** as well.

| Input | Output | Why |
|---|---|---|
| `1 → 2 → 3 → 3 → 4 → 4 → 5` | `1 → 2 → 5` | `3` and `4` appear twice, so both are removed completely |
| `1 → 1 → 1 → 2 → 3` | `2 → 3` | `1` appears three times, so every `1` is removed |
| `1 → 1` | `[]` | the only value is duplicated |

```mermaid
graph LR
    subgraph Before
    A1["1"] --> A2["2"] --> A3["3"] --> A4["3"] --> A5["4"] --> A6["4"] --> A7["5"]
    end
```

```mermaid
graph LR
    subgraph After
    B1["1"] --> B2["2"] --> B5["5"]
    end
```

---

## Core Concept: Skip the Whole Run of Duplicates
When `current` sits on the first node of a run of equal values:

1. **Remember** the duplicated value.
2. **Advance** `current` past every node holding that value. Afterwards `current` is the first node with a different value (or `null`).
3. **Reconnect:** the last *kept* node before the run (`previous`) must now point to `current`, which cuts the whole run out of the list.

If `current` is **not** the start of a duplicate run, the node is unique and is kept: simply move `previous` and `current` forward together.

```mermaid
flowchart TD
    A["current"] --> Q{"current.next != null AND current.val == current.next.val?"}
    Q -- Yes --> S["val = current.val; advance current while current.val == val"]
    S --> R{"previous != null?"}
    R -- Yes --> L["previous.next = current"]
    R -- No --> H["head = current"]
    Q -- No --> K["previous = current; current = current.next"]
```

---

## Approach: Two Pointers (previous and current)
1. Set `current = head` and `previous = null`. `previous` always points to the **last node that is known to be kept**.
2. Loop **while** `current != null`:
   - **Duplicate run starts here** (`current.next != null` and `current.val == current.next.val`):
     - Store `val = current.val`.
     - Inner loop: **while** `current != null && current.val == val`, set `current = current.next`.
     - Reconnect: if `previous != null`, set `previous.next = current`; otherwise the removed run was at the front, so `head = current`.
   - **Otherwise** the node is unique: `previous = current`, `current = current.next`.
3. Return `head`.

Although there are two loops, every node is visited **once**: the inner loop only advances the same `current` pointer that the outer loop uses, so the work is O(n) overall.

The null check `current.next != null` comes **before** reading `current.next.val`; otherwise the last node of the list would cause a `NullPointerException`. The inner loop checks `current != null` first for the same reason.

---

## Worked Examples
List `1 → 2 → 3 → 3 → 4 → 4 → 5`:

| Step | previous | current | Duplicate run? | Action | List state |
|---|---|---|---|---|---|
| 1 | null | 1 | no (`1 != 2`) | `previous = 1`, `current = 2` | `1 → 2 → 3 → 3 → 4 → 4 → 5` |
| 2 | 1 | 2 | no (`2 != 3`) | `previous = 2`, `current = 3` | same |
| 3 | 2 | 3 | yes (`3 == 3`) | skip all `3`s, `current = 4`; `2.next = 4` | `1 → 2 → 4 → 4 → 5` |
| 4 | 2 | 4 | yes (`4 == 4`) | skip all `4`s, `current = 5`; `2.next = 5` | `1 → 2 → 5` |
| 5 | 2 | 5 | no (`5.next` is null) | `previous = 5`, `current = null` | `1 → 2 → 5` |

Result: `1 → 2 → 5`.

List `1 → 1 → 1 → 2 → 3` (duplicates at the front, so the head changes):

| Step | previous | current | Duplicate run? | Action |
|---|---|---|---|---|
| 1 | null | 1 | yes | skip all `1`s, `current = 2`; `previous` is null, so `head = 2` |
| 2 | null | 2 | no | `previous = 2`, `current = 3` |
| 3 | 2 | 3 | no | `previous = 3`, `current = null` |

Result: `2 → 3`.

List `1 → 1` (everything is removed):

| Step | previous | current | Action |
|---|---|---|---|
| 1 | null | 1 | duplicate run; skip both, `current = null`; `previous` is null, so `head = null` |

Result: empty list.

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

### Previous / Current Approach
```java
public static ListNode deleteDuplicates(ListNode head) {
    ListNode current = head;
    ListNode previous = null;

    while (current != null) {
        if (current.next != null && current.val == current.next.val) {
            int val = current.val;
            while (current != null && current.val == val) {
                current = current.next;
            }
            if (previous != null) {
                previous.next = current;
            } else {
                head = current;
            }
        } else {
            previous = current;
            current = current.next;
        }
    }
    return head;
}
```

Run:
```bash
javac RemoveDuplicatesFromSortedListII.java
java RemoveDuplicatesFromSortedListII
```
Expected output:
```
1 2 5
2 3
(empty)
1 2 3
(empty)
1
```

---

## Complexity
Let `n` = number of nodes.

| | Previous / Current Approach |
|---|---|
| Time | **O(n)** — each node is visited once, even though the code has an inner loop |
| Space | **O(1)** — only a few pointers and one `int` |

---

## Tips & Tricks
- `previous` must always be the **last kept node**. Only move it when the current node is unique.
- Compare against the **saved value** in the inner loop, not just `current.next`, so a run of three or more equal nodes is skipped in one go.
- When the removed run is at the very front, `previous` is `null` and the **head must change**.
- Because the list is sorted, no hash set is needed — equal values are always adjacent.

---

## Practice Problems
- LeetCode 83 – Remove Duplicates from Sorted List
- LeetCode 26 – Remove Duplicates from Sorted Array
- LeetCode 203 – Remove Linked List Elements
- LeetCode 19 – Remove Nth Node From End of List

---

## Common Mistakes to Avoid
- Reading `current.next.val` without checking `current.next != null` first.
- Skipping only one duplicate node instead of the whole run (stopping at `current.next` rather than comparing against the saved value).
- Forgetting to update the head when the first nodes are duplicates.
- Moving `previous` forward after skipping a run; it must stay on the last kept node because the next run may also need to be cut out after it.

---

## Summary
- Remove Duplicates from Sorted List II deletes **every** node whose value occurs more than once.
- Use `previous` (last kept node) and `current`. When `current` starts a duplicate run, skip the whole run and link `previous.next` to the node after it; otherwise advance both pointers.
- If the removed run is at the front, update `head` instead.
- Time: **O(n)**, Space: **O(1)**.

